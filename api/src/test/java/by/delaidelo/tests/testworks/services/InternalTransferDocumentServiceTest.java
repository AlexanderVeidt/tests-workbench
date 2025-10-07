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
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@AutoConfigureTestDatabase
@Transactional
public class InternalTransferDocumentServiceTest {

    @Autowired
    private InternalTransferDocumentService service;

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private ProductRepository productRepository;

    @Test
    void shouldCreateInternalTransferDocumentSuccessfully() {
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
        itemDto.setQuantity(new BigDecimal("5"));

        InternalTransferDocumentDto dto = new InternalTransferDocumentDto();
        dto.setDocumentDate(LocalDate.now());
        dto.setDocumentNumber("IT-001");
        dto.setSourceWarehouseId(source.getId());
        dto.setTargetWarehouseId(target.getId());
        dto.setItems(List.of(itemDto));

        InternalTransferDocumentDto created = service.create(dto);

        assertNotNull(created.getId());
        assertEquals("IT-001", created.getDocumentNumber());
        assertEquals(1, created.getItems().size());
        assertFalse(created.isPosted());
    }

}