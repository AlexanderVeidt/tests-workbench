package by.delaidelo.tests.testworks.dao;

import by.delaidelo.tests.testworks.domain.InternalTransferItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InternalTransferItemRepository extends JpaRepository<InternalTransferItem, Long> {

    List<InternalTransferItem> findByProductId(Long productId);

    List<InternalTransferItem> findByDocumentId(Long documentId);

}
