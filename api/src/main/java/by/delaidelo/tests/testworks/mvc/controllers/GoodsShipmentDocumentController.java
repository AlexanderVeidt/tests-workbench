package by.delaidelo.tests.testworks.mvc.controllers;

import by.delaidelo.tests.testworks.dto.GoodsShipmentDocumentDto;
import by.delaidelo.tests.testworks.services.GoodsShipmentDocumentService;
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
@RequestMapping("/api/goods-shipment-documents")
@RequiredArgsConstructor
    public class GoodsShipmentDocumentController {

    private final GoodsShipmentDocumentService goodsShipmentDocumentService;

    @PostMapping
    public ResponseEntity<GoodsShipmentDocumentDto> create(@RequestBody GoodsShipmentDocumentDto dto) {
        GoodsShipmentDocumentDto created = goodsShipmentDocumentService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id:\\d+}")
    public ResponseEntity<GoodsShipmentDocumentDto> update(@PathVariable Long id,
                                                           @RequestBody GoodsShipmentDocumentDto dto) {
        GoodsShipmentDocumentDto updated = goodsShipmentDocumentService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id:\\d+}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        goodsShipmentDocumentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id:\\d+}")
    public ResponseEntity<GoodsShipmentDocumentDto> getById(@PathVariable Long id) {
        GoodsShipmentDocumentDto dto = goodsShipmentDocumentService.getById(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<GoodsShipmentDocumentDto>> getAll() {
        List<GoodsShipmentDocumentDto> documents = goodsShipmentDocumentService.getAll();
        return ResponseEntity.ok(documents);
    }

    @PostMapping("/{id:\\d+}/post")
    public ResponseEntity<Void> post(@PathVariable Long id) {
        goodsShipmentDocumentService.post(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id:\\d+}/unpost")
    public ResponseEntity<Void> unpost(@PathVariable Long id) {
        goodsShipmentDocumentService.unpost(id);
        return ResponseEntity.ok().build();
    }

}
