package by.delaidelo.tests.testworks.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "stock")
public class Stock extends AbstractEntity {

    @ManyToOne
    private Product product;

    @ManyToOne
    private Warehouse warehouse;

    @Column(nullable = false)
    private BigDecimal quantity;
}
