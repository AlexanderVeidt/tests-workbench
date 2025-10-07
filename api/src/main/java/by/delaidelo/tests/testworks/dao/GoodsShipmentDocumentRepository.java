package by.delaidelo.tests.testworks.dao;

import by.delaidelo.tests.testworks.domain.GoodsShipmentDocument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GoodsShipmentDocumentRepository extends JpaRepository<GoodsShipmentDocument, Long> {

    List<GoodsShipmentDocument> findByPosted(boolean posted);
}
