package by.delaidelo.tests.testworks.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "goods_shipment_documents")
public class GoodsShipmentDocument extends AbstractEntity {

    private LocalDate documentDate;

    private String documentNumber;

    @ManyToOne
    private Contractor contractor;

    @ManyToOne
    private Contract contract;

    @ManyToOne
    private Warehouse warehouse;

    @OneToMany(mappedBy = "document", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GoodsShipmentItem> items = new ArrayList<>();

    private boolean posted;

}
