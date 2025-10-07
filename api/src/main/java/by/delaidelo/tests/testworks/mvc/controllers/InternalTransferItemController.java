package by.delaidelo.tests.testworks.mvc.controllers;

import by.delaidelo.tests.testworks.dto.InternalTransferItemDto;
import by.delaidelo.tests.testworks.services.InternalTransferItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/internal-transfer-items")
@RequiredArgsConstructor
public class InternalTransferItemController {

    private final InternalTransferItemService itemService;

    @GetMapping("/{id:\\d+}")
    public ResponseEntity<InternalTransferItemDto> getById(@PathVariable Long id) {
        InternalTransferItemDto dto = itemService.getById(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/by-product/{productId:\\d+}")
    public ResponseEntity<List<InternalTransferItemDto>> getByProduct(@PathVariable Long productId) {
        List<InternalTransferItemDto> items = itemService.getByProduct(productId);
        return ResponseEntity.ok(items);
    }

    @GetMapping("/by-document/{documentId:\\d+}")
    public ResponseEntity<List<InternalTransferItemDto>> getByDocument(@PathVariable Long documentId) {
        List<InternalTransferItemDto> items = itemService.getByDocument(documentId);
        return ResponseEntity.ok(items);
    }

    @DeleteMapping("/{id:\\d+}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        itemService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
