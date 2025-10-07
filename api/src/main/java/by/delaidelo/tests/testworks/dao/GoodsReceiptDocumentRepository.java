package by.delaidelo.tests.testworks.dao;

import by.delaidelo.tests.testworks.domain.GoodsReceiptDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface GoodsReceiptDocumentRepository extends JpaRepository<GoodsReceiptDocument, Long> {

    // Поиск по номеру
    Optional<GoodsReceiptDocument> findByDocumentNumber(String documentNumber);

    // Фильтрация по дате
    List<GoodsReceiptDocument> findByDocumentDateBetween(LocalDate start, LocalDate end);

}
