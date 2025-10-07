package by.delaidelo.tests.testworks.mappers;

import by.delaidelo.tests.testworks.domain.GoodsShipmentDocument;
import by.delaidelo.tests.testworks.dto.GoodsShipmentDocumentDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = { ContractorMapper.class, ContractMapper.class, WarehouseMapper.class })
public interface GoodsShipmentDocumentMapper extends MappableEntity<GoodsShipmentDocument, GoodsShipmentDocumentDto>{
}
