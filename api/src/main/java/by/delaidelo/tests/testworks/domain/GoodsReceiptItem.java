package by.delaidelo.tests.testworks.domain;


import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "goods_receipt_items")
public class GoodsReceiptItem extends AbstractEntity {

    @ManyToOne
    @JoinColumn(name = "document_id")
    private GoodsReceiptDocument document;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private BigDecimal quantity;
    private BigDecimal price;

    @Transient
    public BigDecimal getAmount() {
        return price.multiply(quantity);
    }

}
