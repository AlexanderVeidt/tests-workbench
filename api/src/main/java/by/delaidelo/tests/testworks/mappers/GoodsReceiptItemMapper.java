package by.delaidelo.tests.testworks.mappers;

import by.delaidelo.tests.testworks.domain.GoodsReceiptItem;
import by.delaidelo.tests.testworks.dto.GoodsReceiptItemDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = { ProductMapper.class })
public interface GoodsReceiptItemMapper extends MappableEntity<GoodsReceiptItem, GoodsReceiptItemDto> {

    List<GoodsReceiptItemDto> toDtoList(List<GoodsReceiptItem> items);

    List<GoodsReceiptItem> toEntityList(List<GoodsReceiptItemDto> dtos);

}
