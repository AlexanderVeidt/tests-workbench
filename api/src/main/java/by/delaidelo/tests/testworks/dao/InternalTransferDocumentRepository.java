package by.delaidelo.tests.testworks.dao;

import by.delaidelo.tests.testworks.domain.InternalTransferDocument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InternalTransferDocumentRepository extends JpaRepository<InternalTransferDocument, Long> {

    List<InternalTransferDocument> findByPosted(boolean posted);

}
