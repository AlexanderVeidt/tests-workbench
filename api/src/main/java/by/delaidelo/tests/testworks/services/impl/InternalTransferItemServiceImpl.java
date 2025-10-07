package by.delaidelo.tests.testworks.services.impl;

import by.delaidelo.tests.testworks.dao.InternalTransferItemRepository;
import by.delaidelo.tests.testworks.domain.InternalTransferItem;
import by.delaidelo.tests.testworks.dto.InternalTransferItemDto;
import by.delaidelo.tests.testworks.exception.BusinessException;
import by.delaidelo.tests.testworks.mappers.InternalTransferItemMapper;
import by.delaidelo.tests.testworks.services.InternalTransferItemService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InternalTransferItemServiceImpl implements InternalTransferItemService {

    private final InternalTransferItemRepository itemRepository;
    private final InternalTransferItemMapper mapper;

    @Override
    public InternalTransferItemDto getById(Long id) {
        InternalTransferItem item = itemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Позиция не найдена"));
        return mapper.toDto(item);
    }

    @Override
    public List<InternalTransferItemDto> getByProduct(Long productId) {
        return itemRepository.findByProductId(productId).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InternalTransferItemDto> getByDocument(Long documentId) {
        return itemRepository.findByDocumentId(documentId).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    @Override
    public void delete(Long id) {
        InternalTransferItem item = itemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Позиция не найдена"));
        if (item.getDocument().isPosted()) {
            throw new BusinessException("Нельзя удалить позицию из проведённого документа");
        }
        itemRepository.delete(item);
    }

}
