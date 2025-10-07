package by.delaidelo.tests.testworks.services;

import by.delaidelo.tests.testworks.dto.GoodsShipmentItemDto;

import java.util.List;

public interface GoodsShipmentItemService {

    GoodsShipmentItemDto getById(Long id);

    List<GoodsShipmentItemDto> getByProduct(Long productId);

    List<GoodsShipmentItemDto> getByDocument(Long documentId);

    void delete(Long id);

}
