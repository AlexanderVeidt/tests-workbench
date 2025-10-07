package by.delaidelo.tests.testworks.services;

import by.delaidelo.tests.testworks.dto.AssemblyDocumentDto;

import java.util.List;

public interface AssemblyDocumentService {

    AssemblyDocumentDto create(AssemblyDocumentDto dto);

    AssemblyDocumentDto update(Long id, AssemblyDocumentDto dto);

    void delete(Long id);

    AssemblyDocumentDto getById(Long id);

    List<AssemblyDocumentDto> getAll();

    void post(Long id);

    void unpost(Long id);

}
