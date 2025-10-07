package by.delaidelo.tests.testworks.mvc.controllers;

import by.delaidelo.tests.testworks.dto.DisassemblyDocumentDto;
import by.delaidelo.tests.testworks.services.DisassemblyDocumentService;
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
@RequestMapping("/api/disassembly-documents")
@RequiredArgsConstructor
public class DisassemblyDocumentController {

        private final DisassemblyDocumentService service;

        @PostMapping
        public ResponseEntity<DisassemblyDocumentDto> create(@RequestBody DisassemblyDocumentDto dto) {
        DisassemblyDocumentDto created = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

        @PutMapping("/{id:\\d+}")
        public ResponseEntity<DisassemblyDocumentDto> update(@PathVariable Long id,
            @RequestBody DisassemblyDocumentDto dto) {
        DisassemblyDocumentDto updated = service.update(id, dto);
        return ResponseEntity.ok(updated);
    }

        @DeleteMapping("/{id:\\d+}")
        public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

        @GetMapping("/{id:\\d+}")
        public ResponseEntity<DisassemblyDocumentDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

        @GetMapping
        public ResponseEntity<List<DisassemblyDocumentDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

        @PostMapping("/{id:\\d+}/post")
        public ResponseEntity<Void> post(@PathVariable Long id) {
        service.post(id);
        return ResponseEntity.ok().build();
    }

        @PostMapping("/{id:\\d+}/unpost")
        public ResponseEntity<Void> unpost(@PathVariable Long id) {
        service.unpost(id);
        return ResponseEntity.ok().build();
    }

}
