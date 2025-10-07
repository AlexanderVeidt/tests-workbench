package by.delaidelo.tests.testworks.mvc.controllers;

import by.delaidelo.tests.testworks.dto.GoodsReceiptItemDto;
import by.delaidelo.tests.testworks.services.GoodsReceiptItemService;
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
@RequestMapping("/api/items")
@CrossOrigin("*")
public class GoodsReceiptItemController {

    private final GoodsReceiptItemService goodsReceiptItemService;

    public GoodsReceiptItemController(GoodsReceiptItemService itemService) {
        this.goodsReceiptItemService = itemService;
    }

    @GetMapping
    public List<GoodsReceiptItemDto> getAll() {
        return goodsReceiptItemService.getAll();
    }

    @GetMapping("/{id:\\d+}")
    public GoodsReceiptItemDto getById(@PathVariable Long id) {
        return goodsReceiptItemService.getById(id);
    }

    @PostMapping
    public GoodsReceiptItemDto create(@RequestBody GoodsReceiptItemDto item) {
        return goodsReceiptItemService.create(item);
    }

    @PutMapping("/{id:\\d+}")
    public GoodsReceiptItemDto update(@PathVariable Long id, @RequestBody GoodsReceiptItemDto dto) {
        return goodsReceiptItemService.update(id, dto);
    }

    @DeleteMapping("/{id:\\d+}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        goodsReceiptItemService.delete(id);
        return ResponseEntity.noContent().build();
    }


}
