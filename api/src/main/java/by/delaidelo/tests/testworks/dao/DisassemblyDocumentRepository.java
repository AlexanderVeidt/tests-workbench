package by.delaidelo.tests.testworks.dao;

import by.delaidelo.tests.testworks.domain.DisassemblyDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DisassemblyDocumentRepository extends JpaRepository<DisassemblyDocument, Long> {

    List<DisassemblyDocument> findByPosted(boolean posted);
}
