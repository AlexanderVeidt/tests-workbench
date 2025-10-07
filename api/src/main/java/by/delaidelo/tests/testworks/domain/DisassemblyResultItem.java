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
@Table(name = "disassembly_result_items")
public class DisassemblyResultItem extends AbstractEntity {

    @ManyToOne
    private DisassemblyDocument document;

    @ManyToOne
    private Product product;

    private BigDecimal quantity;

}
