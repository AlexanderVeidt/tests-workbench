package by.delaidelo.tests.testworks.mappers;

import by.delaidelo.tests.testworks.domain.InternalTransferItem;
import by.delaidelo.tests.testworks.dto.InternalTransferItemDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = { ProductMapper.class })
public interface InternalTransferItemMapper extends MappableEntity<InternalTransferItem, InternalTransferItemDto>{

    @Override
    @Mapping(source = "product.id", target = "productId")
    InternalTransferItemDto toDto(InternalTransferItem entity);


}
