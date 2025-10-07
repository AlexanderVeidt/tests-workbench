package by.delaidelo.tests.testworks.services.impl;

import by.delaidelo.tests.testworks.dao.AssemblyDocumentRepository;
import by.delaidelo.tests.testworks.dao.ProductRepository;
import by.delaidelo.tests.testworks.dao.WarehouseRepository;
import by.delaidelo.tests.testworks.domain.AssemblyComponentItem;
import by.delaidelo.tests.testworks.domain.AssemblyDocument;
import by.delaidelo.tests.testworks.domain.AssemblyResultItem;
import by.delaidelo.tests.testworks.dto.AssemblyComponentItemDto;
import by.delaidelo.tests.testworks.dto.AssemblyDocumentDto;
import by.delaidelo.tests.testworks.dto.AssemblyResultItemDto;
import by.delaidelo.tests.testworks.exception.BusinessException;
import by.delaidelo.tests.testworks.mappers.AssemblyMapper;
import by.delaidelo.tests.testworks.services.AssemblyDocumentService;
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
public class AssemblyDocumentServiceImpl implements AssemblyDocumentService {

    private final AssemblyDocumentRepository documentRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final StockService stockService;
    private final AssemblyMapper mapper;

    @Transactional
    @Override
    public AssemblyDocumentDto create(AssemblyDocumentDto dto) {
        AssemblyDocument entity = mapper.toEntity(dto);
        enrichReferences(entity, dto);
        documentRepository.save(entity);
        return mapper.toDto(entity);
    }

    @Transactional
    @Override
    public AssemblyDocumentDto update(Long id, AssemblyDocumentDto dto) {
        AssemblyDocument existing = documentRepository.findById(id)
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
        AssemblyDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        if (document.isPosted()) {
            throw new BusinessException("Нельзя удалить проведённый документ");
        }
        documentRepository.delete(document);
    }

    @Override
    public AssemblyDocumentDto getById(Long id) {
        AssemblyDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        return mapper.toDto(document);
    }

    @Override
    public List<AssemblyDocumentDto> getAll() {
        return documentRepository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    @Override
    public void post(Long id) {
        AssemblyDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        if (document.isPosted()) {
            throw new BusinessException("Документ уже проведён");
        }

        Long warehouseId = document.getWarehouse().getId();

        for (AssemblyComponentItem component : document.getComponents()) {
            Long productId = component.getProduct().getId();
            BigDecimal quantity = component.getQuantity();

            if (!stockService.checkAvailability(productId, warehouseId, quantity)) {
                throw new BusinessException("Недостаточно компонента: " + component.getProduct().getName());
            }

            stockService.decreaseStock(productId, warehouseId, quantity);
        }

        for (AssemblyResultItem result : document.getResults()) {
            stockService.increaseStock(result.getProduct().getId(), warehouseId, result.getQuantity());
        }

        document.setPosted(true);
        documentRepository.save(document);
    }

    @Transactional
    @Override
    public void unpost(Long id) {
        AssemblyDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        if (!document.isPosted()) {
            throw new BusinessException("Документ не проведён");
        }

        Long warehouseId = document.getWarehouse().getId();

        for (AssemblyResultItem result : document.getResults()) {
            stockService.decreaseStock(result.getProduct().getId(), warehouseId, result.getQuantity());
        }

        for (AssemblyComponentItem component : document.getComponents()) {
            stockService.increaseStock(component.getProduct().getId(), warehouseId, component.getQuantity());
        }

        document.setPosted(false);
        documentRepository.save(document);
    }

    private void enrichReferences(AssemblyDocument entity, AssemblyDocumentDto dto) {
        entity.setWarehouse(warehouseRepository.findById(dto.getWarehouseId())
                .orElseThrow(() -> new EntityNotFoundException("Склад не найден")));

        for (int i = 0; i < entity.getComponents().size(); i++) {
            AssemblyComponentItem item = entity.getComponents().get(i);
            AssemblyComponentItemDto itemDto = dto.getComponents().get(i);
            item.setDocument(entity);
            item.setProduct(productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new EntityNotFoundException("Компонент не найден")));
        }

        for (int i = 0; i < entity.getResults().size(); i++) {
            AssemblyResultItem item = entity.getResults().get(i);
            AssemblyResultItemDto itemDto = dto.getResults().get(i);
            item.setDocument(entity);
            item.setProduct(productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new EntityNotFoundException("Результат не найден")));
        }
    }

}
