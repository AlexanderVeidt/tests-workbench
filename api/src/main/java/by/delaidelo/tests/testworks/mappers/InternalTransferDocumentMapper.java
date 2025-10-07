package by.delaidelo.tests.testworks.mappers;

import by.delaidelo.tests.testworks.domain.InternalTransferDocument;
import by.delaidelo.tests.testworks.dto.InternalTransferDocumentDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = { WarehouseMapper.class, ProductMapper.class })
public interface InternalTransferDocumentMapper extends MappableEntity<InternalTransferDocument, InternalTransferDocumentDto>{

}
