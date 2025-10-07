package by.delaidelo.tests.testworks.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class DisassemblyDocumentDto extends BaseDto {

    private LocalDate documentDate;

    private String documentNumber;

    private Long warehouseId;

    private Long sourceProductId;

    private BigDecimal sourceQuantity;

    private boolean posted;

    private List<DisassemblyResultItemDto> results = new ArrayList<>();
}
