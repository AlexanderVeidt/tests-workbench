package by.delaidelo.tests.testworks.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class InternalTransferDocumentDto extends BaseDto{

    private LocalDate documentDate;
    private String documentNumber;
    private Long sourceWarehouseId;
    private Long targetWarehouseId;
    private boolean posted;
    private List<InternalTransferItemDto> items;

}
