package by.delaidelo.tests.testworks.services;

import by.delaidelo.tests.testworks.dto.DisassemblyDocumentDto;

import java.util.List;

public interface DisassemblyDocumentService {

    DisassemblyDocumentDto create(DisassemblyDocumentDto dto);

    DisassemblyDocumentDto update(Long id, DisassemblyDocumentDto dto);

    void delete(Long id);

    DisassemblyDocumentDto getById(Long id);

    List<DisassemblyDocumentDto> getAll();

    void post(Long id);

    void unpost(Long id);

}
