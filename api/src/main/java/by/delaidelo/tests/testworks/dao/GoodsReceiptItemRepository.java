package by.delaidelo.tests.testworks.dao;

import by.delaidelo.tests.testworks.domain.GoodsReceiptItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface GoodsReceiptItemRepository extends JpaRepository<GoodsReceiptItem, Long> {

    List<GoodsReceiptItem> findByDocumentId(Long documentId);

//    @Modifying
//    @Query("UPDATE GoodsReceiptItem g SET g.quantity = :quantity WHERE g.id = :id")
//    void updateQuantity(@Param("id") Long id, @Param("quantity") BigDecimal quantity);

}
