package by.delaidelo.tests.testworks.mvc.controllers;

import by.delaidelo.tests.testworks.dto.InternalTransferDocumentDto;
import by.delaidelo.tests.testworks.services.InternalTransferDocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
@RequestMapping("/api/internal-transfer-documents")
@RequiredArgsConstructor
public class InternalTransferDocumentController {

    private final InternalTransferDocumentService internalTransferDocumentService;

    @PostMapping
    public ResponseEntity<InternalTransferDocumentDto> create(@RequestBody InternalTransferDocumentDto dto) {
        InternalTransferDocumentDto created = internalTransferDocumentService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id:\\d+}")
    public ResponseEntity<InternalTransferDocumentDto> update(@PathVariable Long id,
                                                              @RequestBody InternalTransferDocumentDto dto) {
        InternalTransferDocumentDto updated = internalTransferDocumentService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id:\\d+}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        internalTransferDocumentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id:\\d+}")
    public ResponseEntity<InternalTransferDocumentDto> getById(@PathVariable Long id) {
        InternalTransferDocumentDto dto = internalTransferDocumentService.getById(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<InternalTransferDocumentDto>> getAll() {
        List<InternalTransferDocumentDto> documents = internalTransferDocumentService.getAll();
        return ResponseEntity.ok(documents);
    }

    @PostMapping("/{id:\\d+}/post")
    public ResponseEntity<Void> post(@PathVariable Long id) {
        internalTransferDocumentService.post(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id:\\d+}/unpost")
    public ResponseEntity<Void> unpost(@PathVariable Long id) {
        internalTransferDocumentService.unpost(id);
        return ResponseEntity.ok().build();
    }

}
