package by.delaidelo.tests.testworks.dao;

import by.delaidelo.tests.testworks.domain.AssemblyDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssemblyDocumentRepository extends JpaRepository<AssemblyDocument, Long> {

    List<AssemblyDocument> findByPosted(boolean posted);
}
