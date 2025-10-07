package by.delaidelo.tests.testworks.dao;

import by.delaidelo.tests.testworks.domain.GoodsShipmentItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GoodsShipmentItemRepository extends JpaRepository<GoodsShipmentItem, Long> {

    List<GoodsShipmentItem> findByProductId(Long productId);

    List<GoodsShipmentItem> findByDocumentId(Long documentId);

    @Query("SELECT i FROM GoodsShipmentItem i WHERE i.product.id = :productId AND i.document.posted = true")
    List<GoodsShipmentItem> findPostedByProduct(@Param("productId") Long productId);
}