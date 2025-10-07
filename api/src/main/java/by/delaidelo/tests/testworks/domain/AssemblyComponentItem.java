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
@Table(name = "assembly_component_items")
public class AssemblyComponentItem extends AbstractEntity {

    @ManyToOne
    private AssemblyDocument document;

    @ManyToOne
    private Product product;

    private BigDecimal quantity;

}
