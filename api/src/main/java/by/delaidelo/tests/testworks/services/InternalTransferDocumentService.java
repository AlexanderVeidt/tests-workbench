package by.delaidelo.tests.testworks.services;

import by.delaidelo.tests.testworks.dto.InternalTransferDocumentDto;

import java.util.List;

public interface InternalTransferDocumentService {

    InternalTransferDocumentDto create(InternalTransferDocumentDto dto);

    InternalTransferDocumentDto update(Long id, InternalTransferDocumentDto dto);

    void delete(Long id);

    InternalTransferDocumentDto getById(Long id);

    List<InternalTransferDocumentDto> getAll();

    void post(Long id);    // проведение перемещения

    void unpost(Long id);  // отмена перемещения

}
