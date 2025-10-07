package by.delaidelo.tests.testworks.mappers;

import by.delaidelo.tests.testworks.domain.GoodsShipmentItem;
import by.delaidelo.tests.testworks.dto.GoodsShipmentItemDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = { GoodsShipmentDocumentMapper.class })
public interface GoodsShipmentItemMapper extends MappableEntity<GoodsShipmentItem, GoodsShipmentItemDto>{
}
