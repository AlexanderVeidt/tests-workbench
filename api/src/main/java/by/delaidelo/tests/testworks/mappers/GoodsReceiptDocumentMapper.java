package by.delaidelo.tests.testworks.mappers;

import by.delaidelo.tests.testworks.domain.GoodsReceiptDocument;
import by.delaidelo.tests.testworks.dto.GoodsReceiptDocumentDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = { ContractorMapper.class, ContractMapper.class })
public interface GoodsReceiptDocumentMapper extends MappableEntity<GoodsReceiptDocument, GoodsReceiptDocumentDto> {

//    @Mapping(source = "contractor.id", target = "contractorId")
//    @Mapping(source = "contractor.title", target = "contractorName")
//    @Mapping(source = "contract.id", target = "contractId")
//    @Mapping(source = "contract.contractNumber", target = "contractName")
//    @Mapping(source = "warehouse.id", target = "warehouseId")
//    @Mapping(source = "warehouse.title", target = "warehouseName")
//    GoodsReceiptDocumentDto toDto(GoodsReceiptDocument item);
//
//    @Mapping(source = "contractorId", target = "contractor.id")
//    @Mapping(source = "contractId", target = "contract.id")
//    @Mapping(source = "warehouseId", target = "warehouse.id")
//    GoodsReceiptDocument toEntity(GoodsReceiptDocumentDto dto);

    List<GoodsReceiptDocumentDto> toDtoList(List<GoodsReceiptDocument> items);

    List<GoodsReceiptDocument> toEntityList(List<GoodsReceiptDocumentDto> dtos);

}
