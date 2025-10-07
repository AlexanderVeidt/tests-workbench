package by.delaidelo.tests.testworks.services.impl;

import by.delaidelo.tests.testworks.dao.InternalTransferDocumentRepository;
import by.delaidelo.tests.testworks.dao.ProductRepository;
import by.delaidelo.tests.testworks.dao.WarehouseRepository;
import by.delaidelo.tests.testworks.domain.InternalTransferDocument;
import by.delaidelo.tests.testworks.domain.InternalTransferItem;
import by.delaidelo.tests.testworks.dto.InternalTransferDocumentDto;
import by.delaidelo.tests.testworks.dto.InternalTransferItemDto;
import by.delaidelo.tests.testworks.exception.BusinessException;
import by.delaidelo.tests.testworks.mappers.InternalTransferDocumentMapper;
import by.delaidelo.tests.testworks.services.InternalTransferDocumentService;
import by.delaidelo.tests.testworks.services.StockService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InternalTransferDocumentServiceImpl implements InternalTransferDocumentService {

    private final InternalTransferDocumentRepository documentRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final InternalTransferDocumentMapper mapper;
    private final StockService stockService;

    @Transactional
    @Override
    public InternalTransferDocumentDto create(InternalTransferDocumentDto dto) {
        InternalTransferDocument entity = mapper.fromDto(dto);
        enrichReferences(entity, dto);
        documentRepository.save(entity);
        return mapper.toDto(entity);
    }

    @Transactional
    @Override
    public InternalTransferDocumentDto update(Long id, InternalTransferDocumentDto dto) {
        InternalTransferDocument existing = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        if (existing.isPosted()) {
            throw new BusinessException("Нельзя редактировать проведённый документ");
        }
        mapper.update(existing, dto);
        enrichReferences(existing, dto);
        documentRepository.save(existing);
        return mapper.toDto(existing);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        InternalTransferDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        if (document.isPosted()) {
            throw new BusinessException("Нельзя удалить проведённый документ");
        }
        documentRepository.delete(document);
    }

    @Override
    public InternalTransferDocumentDto getById(Long id) {
        InternalTransferDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        return mapper.toDto(document);
    }

    @Override
    public List<InternalTransferDocumentDto> getAll() {
        return documentRepository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    @Override
    public void post(Long id) {
        InternalTransferDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        if (document.isPosted()) {
            throw new BusinessException("Документ уже проведён");
        }

        Long sourceId = document.getSourceWarehouse().getId();
        Long targetId = document.getTargetWarehouse().getId();

        for (InternalTransferItem item : document.getItems()) {
            Long productId = item.getProduct().getId();
            BigDecimal quantity = item.getQuantity();

            if (!stockService.checkAvailability(productId, sourceId, quantity)) {
                throw new BusinessException("Недостаточно товара: " + item.getProduct().getName());
            }

            stockService.decreaseStock(productId, sourceId, quantity);
            stockService.increaseStock(productId, targetId, quantity);
        }

        document.setPosted(true);
        documentRepository.save(document);
    }

    @Transactional
    @Override
    public void unpost(Long id) {
        InternalTransferDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        if (!document.isPosted()) {
            throw new BusinessException("Документ не проведён");
        }

        Long sourceId = document.getSourceWarehouse().getId();
        Long targetId = document.getTargetWarehouse().getId();

        for (InternalTransferItem item : document.getItems()) {
            Long productId = item.getProduct().getId();
            BigDecimal quantity = item.getQuantity();

            stockService.decreaseStock(productId, targetId, quantity);
            stockService.increaseStock(productId, sourceId, quantity);
        }

        document.setPosted(false);
        documentRepository.save(document);
    }

    private void enrichReferences(InternalTransferDocument entity, InternalTransferDocumentDto dto) {
        entity.setSourceWarehouse(warehouseRepository.findById(dto.getSourceWarehouseId())
                .orElseThrow(() -> new EntityNotFoundException("Исходный склад не найден")));
        entity.setTargetWarehouse(warehouseRepository.findById(dto.getTargetWarehouseId())
                .orElseThrow(() -> new EntityNotFoundException("Целевой склад не найден")));

        List<InternalTransferItemDto> itemDtos = dto.getItems();

        for (int i = 0; i < entity.getItems().size(); i++) {
            InternalTransferItem item = entity.getItems().get(i);
            InternalTransferItemDto itemDto = itemDtos.get(i);

            item.setDocument(entity);
            item.setProduct(productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new EntityNotFoundException("Товар не найден")));
        }
    }



}
