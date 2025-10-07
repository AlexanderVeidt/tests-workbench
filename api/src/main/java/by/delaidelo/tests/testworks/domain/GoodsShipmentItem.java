package by.delaidelo.tests.testworks.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "goods_shipment_items")
public class GoodsShipmentItem extends AbstractEntity {

    private BigDecimal quantity;

    private BigDecimal price;

    private BigDecimal amount;

    @ManyToOne
    private GoodsShipmentDocument document;

    @ManyToOne
    private Product product;
}
