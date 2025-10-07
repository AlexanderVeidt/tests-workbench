package by.delaidelo.tests.testworks.mappers;

import by.delaidelo.tests.testworks.domain.AssemblyComponentItem;
import by.delaidelo.tests.testworks.domain.AssemblyDocument;
import by.delaidelo.tests.testworks.domain.AssemblyResultItem;
import by.delaidelo.tests.testworks.dto.AssemblyComponentItemDto;
import by.delaidelo.tests.testworks.dto.AssemblyDocumentDto;
import by.delaidelo.tests.testworks.dto.AssemblyResultItemDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AssemblyMapper {

    @Mapping(source = "product.id", target = "productId")
    AssemblyComponentItemDto toComponentDto(AssemblyComponentItem entity);

    AssemblyComponentItem toComponentEntity(AssemblyComponentItemDto dto);

    @Mapping(source = "product.id", target = "productId")
    AssemblyResultItemDto toResultDto(AssemblyResultItem entity);

    AssemblyResultItem toResultEntity(AssemblyResultItemDto dto);

    AssemblyDocumentDto toDto(AssemblyDocument entity);

    AssemblyDocument toEntity(AssemblyDocumentDto dto);

    void updateEntity(AssemblyDocumentDto dto, @MappingTarget AssemblyDocument entity);
}
