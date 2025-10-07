package by.delaidelo.tests.testworks.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "disassembly_documents")
public class DisassemblyDocument extends AbstractEntity {

    private LocalDate documentDate;
    private String documentNumber;

    @ManyToOne
    private Warehouse warehouse;

    @ManyToOne
    private Product sourceProduct; // изделие, которое разбираем

    private BigDecimal sourceQuantity;

    @OneToMany(mappedBy = "document", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DisassemblyResultItem> results = new ArrayList<>();

    private boolean posted;

}
