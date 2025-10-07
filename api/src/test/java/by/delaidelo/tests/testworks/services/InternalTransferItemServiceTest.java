package by.delaidelo.tests.testworks.services;

import by.delaidelo.tests.testworks.dao.ProductRepository;
import by.delaidelo.tests.testworks.dao.WarehouseRepository;
import by.delaidelo.tests.testworks.domain.Product;
import by.delaidelo.tests.testworks.domain.Warehouse;
import by.delaidelo.tests.testworks.dto.InternalTransferDocumentDto;
import by.delaidelo.tests.testworks.dto.InternalTransferItemDto;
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
public class InternalTransferItemServiceTest {

    @Autowired
    private InternalTransferItemService itemService;

    @Autowired
    private InternalTransferDocumentService documentService;

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private ProductRepository productRepository;

    @Test
    void shouldGetInternalTransferItemById() {
        Warehouse warehouseA = new Warehouse();
        Warehouse warehouseB = new Warehouse();
        warehouseA.setTitle("Склад A");
        warehouseB.setTitle("Склад B");
        Product productNew = new Product();
        productNew.setName("Товар X");

        Warehouse source = warehouseRepository.save(warehouseA);
        Warehouse target = warehouseRepository.save(warehouseB);
        Product product = productRepository.save(productNew);

        InternalTransferItemDto itemDto = new InternalTransferItemDto();
        itemDto.setProductId(product.getId());
        itemDto.setQuantity(new BigDecimal("3"));

        InternalTransferDocumentDto docDto = new InternalTransferDocumentDto();
        docDto.setDocumentDate(LocalDate.now());
        docDto.setDocumentNumber("IT-002");
        docDto.setSourceWarehouseId(source.getId());
        docDto.setTargetWarehouseId(target.getId());
        docDto.setItems(List.of(itemDto));

        InternalTransferDocumentDto createdDoc = documentService.create(docDto);
        Long itemId = createdDoc.getItems().get(0).getId();

        InternalTransferItemDto fetchedItem = itemService.getById(itemId);

        assertEquals(product.getId(), fetchedItem.getProductId());
        assertEquals(new BigDecimal("3"), fetchedItem.getQuantity());
    }

}