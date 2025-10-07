package by.delaidelo.tests.testworks.services;

import by.delaidelo.tests.testworks.dao.ProductRepository;
import by.delaidelo.tests.testworks.dao.WarehouseRepository;
import by.delaidelo.tests.testworks.domain.Product;
import by.delaidelo.tests.testworks.domain.Warehouse;
import by.delaidelo.tests.testworks.dto.DisassemblyDocumentDto;
import by.delaidelo.tests.testworks.dto.DisassemblyResultItemDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
@AutoConfigureTestDatabase
@Transactional
public class DisassemblyDocumentServiceTest {

    @Autowired
    private DisassemblyDocumentService service;

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private StockService stockService;

    /**
     * Создание документа с исходным изделием и результатами
     *
     * Проведение документа
     *
     * Корректное списание и приход на складе
     *
     * Отсутствие исключений
     */
    @Test
    void shouldDisassembleSuccessfully() {
        // Создание склада /изделия / компонента
        Warehouse warehouseNew = new Warehouse();
        Product productNew = new Product();
        Product productA = new Product();
        Product productB = new Product();

        warehouseNew.setTitle("Склад Y");
        productNew.setName("Изделие Y");
        productA.setName("Компонент A");
        productB.setName("Компонент B");

        // Подготовка склада и товаров
        Warehouse warehouse = warehouseRepository.save(warehouseNew);
        Product sourceProduct = productRepository.save(productNew);
        Product componentA = productRepository.save(productA);
        Product componentB = productRepository.save(productB);

        // Начальные остатки
        stockService.increaseStock(sourceProduct.getId(), warehouse.getId(), new BigDecimal("2"));

        // DTO результата
        DisassemblyResultItemDto resultA = DisassemblyResultItemDto.builder().productId(componentA.getId()).quantity(new BigDecimal("3")).build();
        DisassemblyResultItemDto resultB = DisassemblyResultItemDto.builder().productId(componentB.getId()).quantity(new BigDecimal("2")).build();

        // DTO документа
        DisassemblyDocumentDto docDto = DisassemblyDocumentDto.builder()
                .documentDate(LocalDate.now())
                .documentNumber("DIS-001")
                .warehouseId(warehouse.getId())
                .sourceProductId(sourceProduct.getId())
                .sourceQuantity(new BigDecimal("1"))
                .results(List.of(resultA, resultB))
                .posted(false)
                .build();

        // Создание и проведение
        DisassemblyDocumentDto created = service.create(docDto);
        service.post(created.getId());

        // Проверка остатков
        BigDecimal remainingSource = stockService.getStock(sourceProduct.getId(), warehouse.getId());
        BigDecimal qtyA = stockService.getStock(componentA.getId(), warehouse.getId());
        BigDecimal qtyB = stockService.getStock(componentB.getId(), warehouse.getId());

        assertEquals(new BigDecimal("1"), remainingSource);
        assertEquals(new BigDecimal("3"), qtyA);
        assertEquals(new BigDecimal("2"), qtyB);
    }

    /**
     * Проведение документа: списание изделия, приход компонентов
     *
     * Отмена проведения: возврат изделия, списание компонентов
     *
     * Проверка флага posted
     *
     * Проверка остатков до и после
     */
    @Test
    void shouldUnpostDisassemblyAndRestoreStock() {
        // Подготовка склада и товаров

        Warehouse newWarehouse = new Warehouse();
        Product newSourceProduct = new Product();
        Product newComponentA = new Product();
        Product newComponentB = new Product();

        newWarehouse.setTitle("Склад Z");
        newSourceProduct.setName("Изделие Z");
        newComponentA.setName("Компонент A");
        newComponentB.setName("Компонент B");

        Warehouse warehouse = warehouseRepository.save(newWarehouse);
        Product sourceProduct = productRepository.save(newSourceProduct);
        Product componentA = productRepository.save(newComponentA);
        Product componentB = productRepository.save(newComponentB);

        // Начальные остатки
        stockService.increaseStock(sourceProduct.getId(), warehouse.getId(), new BigDecimal("1"));

        // DTO результата
        DisassemblyResultItemDto resultA = DisassemblyResultItemDto.builder().productId(componentA.getId()).quantity(new BigDecimal("2")).build();
        DisassemblyResultItemDto resultB = DisassemblyResultItemDto.builder().productId(componentB.getId()).quantity(new BigDecimal("1")).build();

        // DTO документа
        DisassemblyDocumentDto docDto = new DisassemblyDocumentDto();
        docDto.setDocumentDate(LocalDate.now());
        docDto.setDocumentNumber("DIS-002");
        docDto.setWarehouseId(warehouse.getId());
        docDto.setSourceProductId(sourceProduct.getId());
        docDto.setSourceQuantity(new BigDecimal("1"));
        docDto.setResults(List.of(resultA, resultB));

        // Создание и проведение
        DisassemblyDocumentDto created = service.create(docDto);
        service.post(created.getId());

        // Проверка после проведения
        assertEquals(new BigDecimal("0"), stockService.getStock(sourceProduct.getId(), warehouse.getId()));
        assertEquals(new BigDecimal("2"), stockService.getStock(componentA.getId(), warehouse.getId()));
        assertEquals(new BigDecimal("1"), stockService.getStock(componentB.getId(), warehouse.getId()));

        // Отмена проведения
        service.unpost(created.getId());

        // Проверка после отмены
        assertEquals(new BigDecimal("1"), stockService.getStock(sourceProduct.getId(), warehouse.getId()));
        assertEquals(BigDecimal.ZERO, stockService.getStock(componentA.getId(), warehouse.getId()));
        assertEquals(BigDecimal.ZERO, stockService.getStock(componentB.getId(), warehouse.getId()));

        // Проверка состояния документа
        DisassemblyDocumentDto unposted = service.getById(created.getId());
        assertFalse(unposted.isPosted());
    }

}