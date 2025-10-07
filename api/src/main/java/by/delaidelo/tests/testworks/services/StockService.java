package by.delaidelo.tests.testworks.services;

import java.math.BigDecimal;

public interface StockService {


    /**
     * Проведение создаёт складскую операцию
     * @param productId
     * @param warehouseId
     * @param quantity
     */
    void increaseStock(Long productId, Long warehouseId, BigDecimal quantity);

    /**
     * Отмена проведения удаляет складскую операцию
     * @param productId
     * @param warehouseId
     * @param quantity
     */
    void decreaseStock(Long productId, Long warehouseId, BigDecimal quantity);

    boolean checkAvailability(Long productId, Long warehouseId, BigDecimal requiredQuantity);

    BigDecimal getStock(Long productId, Long warehouseId);

}
