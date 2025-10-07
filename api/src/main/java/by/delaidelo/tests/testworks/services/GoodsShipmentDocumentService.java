package by.delaidelo.tests.testworks.services;

import by.delaidelo.tests.testworks.dto.GoodsShipmentDocumentDto;

import java.util.List;

public interface GoodsShipmentDocumentService {

    GoodsShipmentDocumentDto create(GoodsShipmentDocumentDto dto);

    GoodsShipmentDocumentDto update(Long id, GoodsShipmentDocumentDto dto);

    void delete(Long id);

    GoodsShipmentDocumentDto getById(Long id);

    List<GoodsShipmentDocumentDto> getAll();

    void post(Long id);    // проведение документа

    void unpost(Long id);  // отмена проведения

}
