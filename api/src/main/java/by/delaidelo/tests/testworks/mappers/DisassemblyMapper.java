package by.delaidelo.tests.testworks.mappers;

import by.delaidelo.tests.testworks.domain.DisassemblyDocument;
import by.delaidelo.tests.testworks.domain.DisassemblyResultItem;
import by.delaidelo.tests.testworks.dto.DisassemblyDocumentDto;
import by.delaidelo.tests.testworks.dto.DisassemblyResultItemDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DisassemblyMapper {

    @Mapping(source = "product.id", target = "productId")
    DisassemblyResultItemDto toResultDto(DisassemblyResultItem entity);

    DisassemblyResultItem toResultEntity(DisassemblyResultItemDto dto);

    DisassemblyDocumentDto toDto(DisassemblyDocument entity);

    DisassemblyDocument toEntity(DisassemblyDocumentDto dto);

    void updateEntity(DisassemblyDocumentDto dto, @MappingTarget DisassemblyDocument entity);
}
