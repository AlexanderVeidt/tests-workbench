package by.delaidelo.tests.testworks.services.impl;

import by.delaidelo.tests.testworks.dao.GoodsShipmentItemRepository;
import by.delaidelo.tests.testworks.domain.GoodsShipmentItem;
import by.delaidelo.tests.testworks.dto.GoodsShipmentItemDto;
import by.delaidelo.tests.testworks.exception.BusinessException;
import by.delaidelo.tests.testworks.mappers.GoodsShipmentItemMapper;
import by.delaidelo.tests.testworks.services.GoodsShipmentItemService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GoodsShipmentItemServiceImpl implements GoodsShipmentItemService {

    private final GoodsShipmentItemRepository itemRepository;
    private final GoodsShipmentItemMapper mapper;

    @Override
    public GoodsShipmentItemDto getById(Long id) {
        GoodsShipmentItem item = itemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Позиция не найдена"));
        return mapper.toDto(item);
    }

    @Override
    public List<GoodsShipmentItemDto> getByProduct(Long productId) {
        return itemRepository.findByProductId(productId).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<GoodsShipmentItemDto> getByDocument(Long documentId) {
        return itemRepository.findByDocumentId(documentId).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        GoodsShipmentItem item = itemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Позиция не найдена"));
        if (item.getDocument().isPosted()) {
            throw new BusinessException("Нельзя удалить позицию из проведённого документа");
        }
        itemRepository.delete(item);
    }

}
