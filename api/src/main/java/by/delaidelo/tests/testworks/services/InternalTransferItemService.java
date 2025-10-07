package by.delaidelo.tests.testworks.services;

import by.delaidelo.tests.testworks.dto.InternalTransferItemDto;

import java.util.List;

public interface InternalTransferItemService {

    InternalTransferItemDto getById(Long id);

    List<InternalTransferItemDto> getByProduct(Long productId);

    List<InternalTransferItemDto> getByDocument(Long documentId);

    void delete(Long id); // если разрешено удаление отдельно

}
