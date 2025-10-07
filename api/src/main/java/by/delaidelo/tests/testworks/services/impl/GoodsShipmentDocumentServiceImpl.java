package by.delaidelo.tests.testworks.services.impl;

import by.delaidelo.tests.testworks.dao.ContractRepository;
import by.delaidelo.tests.testworks.dao.ContractorRepository;
import by.delaidelo.tests.testworks.dao.GoodsShipmentDocumentRepository;
import by.delaidelo.tests.testworks.dao.ProductRepository;
import by.delaidelo.tests.testworks.dao.WarehouseRepository;
import by.delaidelo.tests.testworks.domain.GoodsShipmentDocument;
import by.delaidelo.tests.testworks.domain.GoodsShipmentItem;
import by.delaidelo.tests.testworks.dto.GoodsShipmentDocumentDto;
import by.delaidelo.tests.testworks.exception.BusinessException;
import by.delaidelo.tests.testworks.mappers.GoodsShipmentDocumentMapper;
import by.delaidelo.tests.testworks.services.GoodsShipmentDocumentService;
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
public class GoodsShipmentDocumentServiceImpl implements GoodsShipmentDocumentService {

    private final GoodsShipmentDocumentRepository documentRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final ContractorRepository contractorRepository;
    private final ContractRepository contractRepository;
    private final StockService stockService;
    private final GoodsShipmentDocumentMapper mapper; // MapStruct

    @Transactional
    @Override
    public GoodsShipmentDocumentDto create(GoodsShipmentDocumentDto dto) {
        GoodsShipmentDocument entity = mapper.fromDto(dto);
        enrichReferences(entity, dto);
        documentRepository.save(entity);
        return mapper.toDto(entity);
    }

    @Transactional
    @Override
    public GoodsShipmentDocumentDto update(Long id, GoodsShipmentDocumentDto dto) {
        GoodsShipmentDocument existing = documentRepository.findById(id)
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
        GoodsShipmentDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        if (document.isPosted()) {
            throw new BusinessException("Нельзя удалить проведённый документ");
        }
        documentRepository.delete(document);
    }

    @Override
    public GoodsShipmentDocumentDto getById(Long id) {
        GoodsShipmentDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        return mapper.toDto(document);
    }

    @Override
    public List<GoodsShipmentDocumentDto> getAll() {
        return documentRepository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    @Override
    public void post(Long id) {
        GoodsShipmentDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        if (document.isPosted()) {
            throw new BusinessException("Документ уже проведён");
        }

        for (GoodsShipmentItem item : document.getItems()) {
            Long productId = item.getProduct().getId();
            Long warehouseId = document.getWarehouse().getId();
            BigDecimal quantity = item.getQuantity();

            if (!stockService.checkAvailability(productId, warehouseId, quantity)) {
                throw new BusinessException("Недостаточно товара: " + item.getProduct().getName());
            }

            stockService.decreaseStock(productId, warehouseId, quantity);
        }

        document.setPosted(true);
        documentRepository.save(document);
    }

    @Transactional
    @Override
    public void unpost(Long id) {
        GoodsShipmentDocument document = documentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден"));
        if (!document.isPosted()) {
            throw new BusinessException("Документ не проведён");
        }

        for (GoodsShipmentItem item : document.getItems()) {
            Long productId = item.getProduct().getId();
            Long warehouseId = document.getWarehouse().getId();
            BigDecimal quantity = item.getQuantity();

            stockService.increaseStock(productId, warehouseId, quantity);
        }

        document.setPosted(false);
        documentRepository.save(document);
    }

    private void enrichReferences(GoodsShipmentDocument entity, GoodsShipmentDocumentDto dto) {
        entity.setWarehouse(warehouseRepository.findById(dto.getWarehouseId())
                .orElseThrow(() -> new EntityNotFoundException("Склад не найден")));
        entity.setContractor(contractorRepository.findById(dto.getContractorId())
                .orElseThrow(() -> new EntityNotFoundException("Контрагент не найден")));
        entity.setContract(contractRepository.findById(dto.getContractId())
                .orElseThrow(() -> new EntityNotFoundException("Договор не найден")));

        for (GoodsShipmentItem item : entity.getItems()) {
            item.setDocument(entity);
            item.setProduct(productRepository.findById(item.getProduct().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Товар не найден")));
            item.setAmount(item.getPrice().multiply(item.getQuantity()));
        }
    }

}
