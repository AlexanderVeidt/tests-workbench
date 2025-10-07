package by.delaidelo.tests.testworks.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class GoodsShipmentDocumentDto extends BaseDto {

    private LocalDate documentDate;
    private String documentNumber;
    private Long contractorId;
    private Long contractId;
    private Long warehouseId;
    private boolean posted;
    private List<GoodsShipmentItemDto> items;

}
