package by.delaidelo.tests.testworks.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class GoodsShipmentItemDto extends BaseDto{

    private Long productId;
    private BigDecimal quantity;
    private BigDecimal price;
    private BigDecimal amount;

}
