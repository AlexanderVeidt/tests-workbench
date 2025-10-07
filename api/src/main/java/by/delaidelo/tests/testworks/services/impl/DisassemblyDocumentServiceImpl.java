package by.delaidelo.tests.testworks.services.impl;

import by.delaidelo.tests.testworks.dao.DisassemblyDocumentRepository;
import by.delaidelo.tests.testworks.dao.ProductRepository;
import by.delaidelo.tests.testworks.dao.WarehouseRepository;
import by.delaidelo.tests.testworks.domain.DisassemblyDocument;
import by.delaidelo.tests.testworks.domain.DisassemblyResultItem;
import by.delaidelo.tests.testworks.dto.DisassemblyDocumentDto;
import by.delaidelo.tests.testworks.dto.DisassemblyResultItemDto;
import by.delaidelo.tests.testworks.exception.BusinessException;
import by.delaidelo.tests.testworks.mappers.DisassemblyMapper;
import by.delaidelo.tests.testworks.services.DisassemblyDocumentService;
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
public class DisassemblyDocumentServiceImpl implements DisassemblyDocumentService {

    private final DisassemblyDocumentRepository documentRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final StockService stockService;
    private final DisassemblyMapper mapper;

    @Transactional
    @Override
    public DisassemblyDocumentDto create(DisassemblyDocumentDto dto) {
        DisassemblyDocument entity = mapper.toEntity(dto);
        enrichReferences(entity, dto);
        documentRepository.save(entity);
        return mapper.toDto(entity);
    }

    @Transactional
    @Override
    public DisassemblyDocumentDto update(Long id, DisassemblyDocumentDto dto) {
        DisassemblyDocument existing = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        if (existing.isPosted()) {
            throw new BusinessException("Нельзя редактировать проведённый документ");
        }
        mapper.updateEntity(dto, existing);
        enrichReferences(existing, dto);
        documentRepository.save(existing);
        return mapper.toDto(existing);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        DisassemblyDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        if (document.isPosted()) {
            throw new BusinessException("Нельзя удалить проведённый документ");
        }
        documentRepository.delete(document);
    }

    @Override
    public DisassemblyDocumentDto getById(Long id) {
        DisassemblyDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        return mapper.toDto(document);
    }

    @Override
    public List<DisassemblyDocumentDto> getAll() {
        return documentRepository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    @Override
    public void post(Long id) {
        DisassemblyDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        if (document.isPosted()) {
            throw new BusinessException("Документ уже проведён");
        }

        Long warehouseId = document.getWarehouse().getId();
        Long sourceProductId = document.getSourceProduct().getId();
        BigDecimal sourceQty = document.getSourceQuantity();

        if (!stockService.checkAvailability(sourceProductId, warehouseId, sourceQty)) {
            throw new BusinessException("Недостаточно изделия на складе");
        }

        stockService.decreaseStock(sourceProductId, warehouseId, sourceQty);

        for (DisassemblyResultItem result : document.getResults()) {
            stockService.increaseStock(result.getProduct().getId(), warehouseId, result.getQuantity());
        }

        document.setPosted(true);
        documentRepository.save(document);
    }

    @Transactional
    @Override
    public void unpost(Long id) {
        DisassemblyDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        if (!document.isPosted()) {
            throw new BusinessException("Документ не проведён");
        }

        Long warehouseId = document.getWarehouse().getId();
        Long sourceProductId = document.getSourceProduct().getId();
        BigDecimal sourceQty = document.getSourceQuantity();

        for (DisassemblyResultItem result : document.getResults()) {
            stockService.decreaseStock(result.getProduct().getId(), warehouseId, result.getQuantity());
        }

        stockService.increaseStock(sourceProductId, warehouseId, sourceQty);

        document.setPosted(false);
        documentRepository.save(document);
    }

    private void enrichReferences(DisassemblyDocument entity, DisassemblyDocumentDto dto) {
        entity.setWarehouse(warehouseRepository.findById(dto.getWarehouseId())
                .orElseThrow(() -> new EntityNotFoundException("Склад не найден")));

        entity.setSourceProduct(productRepository.findById(dto.getSourceProductId())
                .orElseThrow(() -> new EntityNotFoundException("Изделие не найдено")));

        for (int i = 0; i < entity.getResults().size(); i++) {
            DisassemblyResultItem item = entity.getResults().get(i);
            DisassemblyResultItemDto itemDto = dto.getResults().get(i);
            item.setDocument(entity);
            item.setProduct(productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new EntityNotFoundException("Компонент не найден")));
        }
    }
}
