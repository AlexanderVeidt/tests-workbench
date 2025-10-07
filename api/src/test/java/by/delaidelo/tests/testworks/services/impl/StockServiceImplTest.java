package by.delaidelo.tests.testworks.services.impl;

import by.delaidelo.tests.testworks.dao.ProductRepository;
import by.delaidelo.tests.testworks.dao.StockRepository;
import by.delaidelo.tests.testworks.dao.WarehouseRepository;
import by.delaidelo.tests.testworks.domain.Product;
import by.delaidelo.tests.testworks.domain.Warehouse;
import by.delaidelo.tests.testworks.exception.BusinessException;
import by.delaidelo.tests.testworks.services.StockService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class StockServiceImplTest {

    @Autowired
    private StockService stockService;

    @Autowired
    private StockRepository stockRepository;
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Test
    void shouldIncreaseStockSuccessfully() {
        Product product = createProduct();
        Warehouse warehouse = createWarehouse();
        stockService.increaseStock(product.getId(), warehouse.getId(), new BigDecimal("10.00"));
        BigDecimal result = stockService.getStock(product.getId(), warehouse.getId());
        BigDecimal expected = new BigDecimal("10.00").setScale(2);
        assertEquals(expected, result);
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {
        Long productId = 999L; // несуществующий
        Product product = createProduct();
        Warehouse warehouse = createWarehouse();

        EntityNotFoundException exception = assertThrows(
                EntityNotFoundException.class,
                () -> stockService.increaseStock(productId, warehouse.getId(), new BigDecimal("5"))
        );
        assertNotNull(exception.getMessage());
        assertFalse(exception.getMessage().isBlank());
    }

    @Test
    void shouldThrowExceptionWhenStockIsInsufficient() {
        Product product = createProduct();
        Warehouse warehouse = createWarehouse();

        stockService.increaseStock(product.getId(), warehouse.getId(), new BigDecimal("5"));

        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> stockService.decreaseStock(product.getId(), warehouse.getId(), new BigDecimal("10"))
        );
        assertNotNull(exception.getMessage());
        assertFalse(exception.getMessage().isBlank());
    }

    private Product createProduct() {
        Product product = new Product();
        product.setName("Test Product " + UUID.randomUUID());
        product.setPrice(new BigDecimal("100"));
        product.setUnit("шт");
        return productRepository.save(product);
    }

    private Warehouse createWarehouse() {
        Warehouse warehouse = new Warehouse();
        warehouse.setTitle("Main Warehouse");
        return warehouseRepository.save(warehouse);
    }


}