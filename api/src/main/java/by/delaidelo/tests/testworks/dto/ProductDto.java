package by.delaidelo.tests.testworks.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ProductDto extends BaseDto{

    private String name;
    private String code;
    private String unit;
    private BigDecimal price;
}
