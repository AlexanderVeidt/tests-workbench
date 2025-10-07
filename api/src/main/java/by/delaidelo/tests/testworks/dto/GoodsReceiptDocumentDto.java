package by.delaidelo.tests.testworks.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class GoodsReceiptDocumentDto extends BaseDto{

    private LocalDate documentDate;
    private String documentNumber;

    private Long contractorId;
    private String contractorName;

    private Long contractId;
    private String contractName;

    private Long warehouseId;
    private String warehouseName;

    private List<GoodsReceiptItemDto> items;

    private String comment;
    private boolean posted;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
