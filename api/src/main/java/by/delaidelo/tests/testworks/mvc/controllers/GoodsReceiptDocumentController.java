package by.delaidelo.tests.testworks.mvc.controllers;

import by.delaidelo.tests.testworks.dto.GoodsReceiptDocumentDto;
import by.delaidelo.tests.testworks.services.GoodsReceiptDocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin("*")
@RequiredArgsConstructor
public class GoodsReceiptDocumentController {

    private final GoodsReceiptDocumentService goodsReceiptDocumentService;

    @GetMapping
    public List<GoodsReceiptDocumentDto> getAll() {
        return goodsReceiptDocumentService.getAll();
    }

    @GetMapping("/{id:\\d+}")
    public GoodsReceiptDocumentDto getById(@PathVariable Long id) {
        return goodsReceiptDocumentService.getById(id);
    }

    @PostMapping
    public GoodsReceiptDocumentDto create(@RequestBody GoodsReceiptDocumentDto document) {
        return goodsReceiptDocumentService.create(document);
    }

    @PutMapping("/{id:\\d+}")
    public GoodsReceiptDocumentDto update(@PathVariable Long id, @RequestBody GoodsReceiptDocumentDto document) {
        return goodsReceiptDocumentService.update(id, document);
    }

    @DeleteMapping("/{id:\\d+}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        goodsReceiptDocumentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * "проведение"
     * @param id
     */
    @PostMapping("/{id:\\d+}/post")
    public void postDocument(@PathVariable Long id) {
        goodsReceiptDocumentService.postDocument(id);
    }

    /**
     * "отмена проведения"
     * @param id
     */
    @PostMapping("/{id:\\d+}/unpost")
    public void unPostDocument(@PathVariable Long id) {
        goodsReceiptDocumentService.unPostDocument(id);
    }

}
