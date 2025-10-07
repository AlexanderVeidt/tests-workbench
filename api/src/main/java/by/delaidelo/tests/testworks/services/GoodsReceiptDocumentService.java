package by.delaidelo.tests.testworks.services;

import by.delaidelo.tests.testworks.dao.ContractRepository;
import by.delaidelo.tests.testworks.dao.ContractorRepository;
import by.delaidelo.tests.testworks.dao.GoodsReceiptDocumentRepository;
import by.delaidelo.tests.testworks.dao.WarehouseRepository;
import by.delaidelo.tests.testworks.domain.GoodsReceiptDocument;
import by.delaidelo.tests.testworks.domain.GoodsReceiptItem;
import by.delaidelo.tests.testworks.domain.Warehouse;
import by.delaidelo.tests.testworks.dto.GoodsReceiptDocumentDto;
import by.delaidelo.tests.testworks.mappers.GoodsReceiptDocumentMapper;
import by.delaidelo.tests.testworks.mappers.GoodsReceiptItemMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Transactional(readOnly = true)
@Service
public class GoodsReceiptDocumentService {

    private final GoodsReceiptDocumentRepository goodsReceiptDocumentRepository;

    private final GoodsReceiptDocumentMapper goodsReceiptDocumentMapper;

    private final GoodsReceiptItemMapper goodsReceiptItemMapper;

    private final ContractRepository contractRepository;

    private final ContractorRepository contractorRepository;

    private final WarehouseRepository warehouseRepository;

    private final StockService stockService;

    public List<GoodsReceiptDocumentDto> getAll() {
        List<GoodsReceiptDocument> documents = goodsReceiptDocumentRepository.findAll();
        return goodsReceiptDocumentMapper.toDtoList(documents);
    }

    public GoodsReceiptDocumentDto getById(Long id) {
        GoodsReceiptDocument item = goodsReceiptDocumentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("GoodsReceiptDocument not found: " + id));
        return goodsReceiptDocumentMapper.toDto(item);
    }

    @Transactional
    public GoodsReceiptDocumentDto create(GoodsReceiptDocumentDto document) {
        GoodsReceiptDocument entity = goodsReceiptDocumentMapper.fromDto(document);
        GoodsReceiptDocument saved = goodsReceiptDocumentRepository.save(entity);
        return goodsReceiptDocumentMapper.toDto(saved);
    }

    @Transactional
    public GoodsReceiptDocumentDto update(Long id, GoodsReceiptDocumentDto dto) {
        GoodsReceiptDocument existing = goodsReceiptDocumentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден: id=" + id));

        // Обновляем поля вручную
        existing.setDocumentDate(dto.getDocumentDate());
        existing.setDocumentNumber(dto.getDocumentNumber());
        existing.setContractor(contractorRepository.findById(dto.getContractorId())
                .orElseThrow(() -> new EntityNotFoundException("Контрагент не найден: id=" + dto.getContractorId())));
        existing.setContract(contractRepository.findById(dto.getContractId())
                .orElseThrow(() -> new EntityNotFoundException("Договор не найден: id=" + dto.getContractId())));
        existing.setWarehouse(warehouseRepository.findById(dto.getWarehouseId())
                .orElseThrow(() -> new EntityNotFoundException("Склад не найден: id=" + dto.getWarehouseId())));
        existing.setComment(dto.getComment());
        existing.setPosted(dto.isPosted());

        // Обновление строк документа
        existing.getItems().clear();
        List<GoodsReceiptItem> items = dto.getItems().stream()
                .map(itemDto -> {
                    GoodsReceiptItem item = goodsReceiptItemMapper.fromDto(itemDto);
                    item.setDocument(existing);
                    return item;
                })
                .collect(Collectors.toList());
        existing.getItems().addAll(items);

        GoodsReceiptDocument saved = goodsReceiptDocumentRepository.save(existing);
        return goodsReceiptDocumentMapper.toDto(saved);
    }

    @Transactional
    public void delete(Long id) {
        GoodsReceiptDocument document = goodsReceiptDocumentRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Сущность не найдена: GoodsReceiptDocument id=" + id));
                goodsReceiptDocumentRepository.delete(document);
    }

    @Transactional
    public void postDocument(Long id) {
        GoodsReceiptDocument document = goodsReceiptDocumentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден: id=" + id));
        if (document.isPosted()) {
            throw new IllegalStateException("Документ уже проведён");
        }
        Warehouse warehouse = document.getWarehouse();
        for (GoodsReceiptItem item : document.getItems()) {
            stockService.increaseStock(item.getProduct().getId(), warehouse.getId(), item.getQuantity());

            // в истории — создать связанные операции
//            stockTransactionRepository.deleteByDocumentIdAndItemId(document.getId(), item.getId());
        }
        document.setPosted(true);
        goodsReceiptDocumentRepository.save(document);
    }

    @Transactional
    public void unPostDocument(Long id) {
        GoodsReceiptDocument document = goodsReceiptDocumentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Документ не найден: id=" + id));

        if (!document.isPosted()) {
            throw new IllegalStateException("Документ не проведён — отмена невозможна");
        }

        Warehouse warehouse = document.getWarehouse();

        for (GoodsReceiptItem item : document.getItems()) {
            stockService.decreaseStock(item.getProduct().getId(), warehouse.getId(), item.getQuantity());

            // из истории — удалить связанные операции
//            stockTransactionRepository.deleteByDocumentIdAndItemId(document.getId(), item.getId());
        }

        document.setPosted(false);
        goodsReceiptDocumentRepository.save(document);
    }


}
