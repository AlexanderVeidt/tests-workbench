package by.delaidelo.tests.testworks.services;

import by.delaidelo.tests.testworks.dao.GoodsReceiptItemRepository;
import by.delaidelo.tests.testworks.dao.ProductRepository;
import by.delaidelo.tests.testworks.domain.GoodsReceiptItem;
import by.delaidelo.tests.testworks.dto.GoodsReceiptItemDto;
import by.delaidelo.tests.testworks.mappers.GoodsReceiptItemMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Transactional(readOnly = true)
@Service
public class GoodsReceiptItemService {

    private final GoodsReceiptItemRepository goodsReceiptItemRepository;

    private final GoodsReceiptItemMapper goodsReceiptItemMapper;

    private final ProductRepository productRepository;


    public List<GoodsReceiptItemDto> getAll() {
        return goodsReceiptItemMapper.toDtoList(goodsReceiptItemRepository.findAll());
    }

    public GoodsReceiptItemDto getById(Long id) {
        GoodsReceiptItem item = goodsReceiptItemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("GoodsReceiptItem not found: " + id));
        return goodsReceiptItemMapper.toDto(item);
    }

    @Transactional
    public GoodsReceiptItemDto create(GoodsReceiptItemDto dto) {
        GoodsReceiptItem entity = goodsReceiptItemMapper.fromDto(dto);
        GoodsReceiptItem saved = goodsReceiptItemRepository.save(entity);
        return goodsReceiptItemMapper.toDto(saved);
    }

    @Transactional
    public GoodsReceiptItemDto update(Long id, GoodsReceiptItemDto dto) {
        GoodsReceiptItem existing = goodsReceiptItemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Item not found: " + id));

        // Обновляем поля вручную
        existing.setQuantity(dto.getQuantity());
        existing.setPrice(dto.getPrice());
        existing.setProduct(productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new EntityNotFoundException("Product not found: " + dto.getProductId())));

        GoodsReceiptItem saved = goodsReceiptItemRepository.save(existing);
        return goodsReceiptItemMapper.toDto(saved);
    }

    @Transactional
    public void delete(Long id) {
        GoodsReceiptItem item = goodsReceiptItemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Сущность не найдена: GoodsReceiptItem id=" + id));
        goodsReceiptItemRepository.delete(item);
    }


}
