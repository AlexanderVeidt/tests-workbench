package by.delaidelo.tests.testworks.services.impl;

import by.delaidelo.tests.testworks.dao.ProductRepository;
import by.delaidelo.tests.testworks.dao.StockRepository;
import by.delaidelo.tests.testworks.dao.WarehouseRepository;
import by.delaidelo.tests.testworks.domain.Product;
import by.delaidelo.tests.testworks.domain.Stock;
import by.delaidelo.tests.testworks.domain.Warehouse;
import by.delaidelo.tests.testworks.exception.BusinessException;
import by.delaidelo.tests.testworks.services.StockService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@RequiredArgsConstructor
@Service
public class StockServiceImpl implements StockService {

    private final StockRepository stockRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;

    @Transactional
    @Override
    public void increaseStock(Long productId, Long warehouseId, BigDecimal quantity) {
        Stock stock = stockRepository.findByProductIdAndWarehouseId(productId, warehouseId)
                .orElseGet(() -> createNewStock(productId, warehouseId));

        stock.setQuantity(stock.getQuantity().add(quantity));
        stockRepository.save(stock);
    }

    @Transactional
    @Override
    public void decreaseStock(Long productId, Long warehouseId, BigDecimal quantity) {
        Stock stock = stockRepository.findByProductIdAndWarehouseId(productId, warehouseId)
                .orElseThrow(() -> new EntityNotFoundException("Остаток не найден"));

        if (stock.getQuantity().compareTo(quantity) < 0) {
            throw new BusinessException("Not enough goods in stock");
        }

        stock.setQuantity(stock.getQuantity().subtract(quantity));
        stockRepository.save(stock);
    }

    @Override
    public boolean checkAvailability(Long productId, Long warehouseId, BigDecimal requiredQuantity) {
        return stockRepository.findByProductIdAndWarehouseId(productId, warehouseId)
                .map(stock -> stock.getQuantity().compareTo(requiredQuantity) >= 0)
                .orElse(false);
    }

    @Override
    public BigDecimal getStock(Long productId, Long warehouseId) {
        return stockRepository.findByProductIdAndWarehouseId(productId, warehouseId)
                .map(Stock::getQuantity)
                .orElse(BigDecimal.ZERO);
    }

    private Stock createNewStock(Long productId, Long warehouseId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Продукт не найден"));
        Warehouse warehouse = warehouseRepository.findById(warehouseId)
                .orElseThrow(() -> new EntityNotFoundException("Склад не найден"));

        Stock stock = new Stock();
        stock.setProduct(product);
        stock.setWarehouse(warehouse);
        stock.setQuantity(BigDecimal.ZERO);

        return stock;
    }

}
