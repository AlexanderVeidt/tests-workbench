package by.delaidelo.tests.testworks.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class AssemblyDocumentDto extends BaseDto {

    private LocalDate documentDate;

    private String documentNumber;

    private Long warehouseId;

    private boolean posted;

    private List<AssemblyComponentItemDto> components = new ArrayList<>();

    private List<AssemblyResultItemDto> results = new ArrayList<>();
}
