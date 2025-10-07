package by.delaidelo.tests.testworks.services;

import by.delaidelo.tests.testworks.dao.ProductRepository;
import by.delaidelo.tests.testworks.dao.WarehouseRepository;
import by.delaidelo.tests.testworks.domain.Product;
import by.delaidelo.tests.testworks.domain.Warehouse;
import by.delaidelo.tests.testworks.dto.AssemblyComponentItemDto;
import by.delaidelo.tests.testworks.dto.AssemblyDocumentDto;
import by.delaidelo.tests.testworks.dto.AssemblyResultItemDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@AutoConfigureTestDatabase
@Transactional
public class AssemblyDocumentServiceTest {

    @Autowired
    private AssemblyDocumentService service;

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private StockService stockService;

    @Test
    void shouldAssembleSuccessfully() {
        // Подготовка склада и товаров
        Warehouse warehouseX = new Warehouse();
        Product productA = new Product();
        Product productB = new Product();
        Product productX = new Product();

        warehouseX.setTitle("Склад X");
        productA.setName("Компонент A");
        productB.setName("Компонент B");
        productX.setName("Изделие X");

        Warehouse warehouse = warehouseRepository.save(warehouseX);
        Product componentA = productRepository.save(productA);
        Product componentB = productRepository.save(productB);
        Product resultX = productRepository.save(productX);

        // Начальные остатки
        stockService.increaseStock(componentA.getId(), warehouse.getId(), new BigDecimal("10"));
        stockService.increaseStock(componentB.getId(), warehouse.getId(), new BigDecimal("5"));

        // DTO компонентов
        AssemblyComponentItemDto compA = AssemblyComponentItemDto.builder().productId(componentA.getId()).quantity(new BigDecimal("3")).build();
        AssemblyComponentItemDto compB = AssemblyComponentItemDto.builder().productId(componentB.getId()).quantity(new BigDecimal("2")).build();

        // DTO результата
        AssemblyResultItemDto result = AssemblyResultItemDto.builder().productId(resultX.getId()).quantity(new BigDecimal("1")).build();

        // DTO документа
        AssemblyDocumentDto docDto = new AssemblyDocumentDto();
        docDto.setDocumentDate(LocalDate.now());
        docDto.setDocumentNumber("ASM-001");
        docDto.setWarehouseId(warehouse.getId());
        docDto.setComponents(List.of(compA, compB));
        docDto.setResults(List.of(result));

        // Создание и проведение
        AssemblyDocumentDto created = service.create(docDto);
        service.post(created.getId());

        // Проверка остатков
        BigDecimal remainingA = stockService.getStock(componentA.getId(), warehouse.getId());
        BigDecimal remainingB = stockService.getStock(componentB.getId(), warehouse.getId());
        BigDecimal resultQty = stockService.getStock(resultX.getId(), warehouse.getId());

        assertEquals(new BigDecimal("7"), remainingA);
        assertEquals(new BigDecimal("3"), remainingB);
        assertEquals(new BigDecimal("1"), resultQty);
    }

}