package by.delaidelo.tests.testworks.mvc.controllers;

import by.delaidelo.tests.testworks.dto.GoodsShipmentItemDto;
import by.delaidelo.tests.testworks.services.GoodsShipmentItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/goods-shipment-items")
@RequiredArgsConstructor
public class GoodsShipmentItemController {

    private final GoodsShipmentItemService itemService;

    @GetMapping("/{id:\\d+}")
    public ResponseEntity<GoodsShipmentItemDto> getById(@PathVariable Long id) {
        GoodsShipmentItemDto dto = itemService.getById(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/by-product/{productId:\\d+}")
    public ResponseEntity<List<GoodsShipmentItemDto>> getByProduct(@PathVariable Long productId) {
        List<GoodsShipmentItemDto> items = itemService.getByProduct(productId);
        return ResponseEntity.ok(items);
    }

    @GetMapping("/by-document/{documentId:\\d+}")
    public ResponseEntity<List<GoodsShipmentItemDto>> getByDocument(@PathVariable Long documentId) {
        List<GoodsShipmentItemDto> items = itemService.getByDocument(documentId);
        return ResponseEntity.ok(items);
    }

    @DeleteMapping("/{id:\\d+}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        itemService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
