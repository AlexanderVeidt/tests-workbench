package by.delaidelo.tests.testworks.services;

import by.delaidelo.tests.testworks.dao.GoodsReceiptDocumentRepository;
import by.delaidelo.tests.testworks.domain.GoodsReceiptDocument;
import by.delaidelo.tests.testworks.dto.GoodsReceiptDocumentDto;
import by.delaidelo.tests.testworks.dto.GoodsReceiptItemDto;
import by.delaidelo.tests.testworks.mappers.GoodsReceiptDocumentMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GoodsReceiptDocumentServiceTest {

    @InjectMocks
    private GoodsReceiptDocumentService service;

    @Mock
    private GoodsReceiptDocumentRepository documentRepository;

    @Mock
    private StockService stockService;

    @Mock
    private GoodsReceiptItemService itemService;

    @Mock
    private GoodsReceiptDocumentMapper goodsReceiptDocumentMapper;


    @Test
    void shouldCreateDocumentSuccessfully() {
        GoodsReceiptDocumentDto dto = createTestDto();
        GoodsReceiptDocument entity = createTestEntity();

        when(documentRepository.save(any())).thenReturn(entity);
        when(goodsReceiptDocumentMapper.fromDto(dto)).thenReturn(entity);
        when(goodsReceiptDocumentMapper.toDto(entity)).thenReturn(dto);


        GoodsReceiptDocumentDto result = service.create(dto);

        assertNotNull(result);
        assertEquals(dto.getContractorId(), result.getContractorId());
        verify(documentRepository).save(any());
    }

    @Test
    void shouldPostDocumentAndCreateStockOperation() {
        GoodsReceiptDocument document = createTestEntity();
        document.setPosted(false);

        when(documentRepository.findById(1L)).thenReturn(Optional.of(document));
        when(documentRepository.save(any())).thenReturn(document);

        service.postDocument(1L);

        assertTrue(document.isPosted());

        verify(stockService, times(document.getItems().size()))
                .increaseStock(anyLong(), anyLong(), any(BigDecimal.class));
        verify(documentRepository).save(document);

    }

    @Test
    void shouldUnpostDocumentAndRemoveStockOperation() {
        GoodsReceiptDocument document = createTestEntity();
        document.setPosted(true);

        when(documentRepository.findById(1L)).thenReturn(Optional.of(document));
        when(documentRepository.save(any())).thenReturn(document);

        service.unPostDocument(1L);

        assertFalse(document.isPosted());

        verify(stockService, times(document.getItems().size()))
                .decreaseStock(anyLong(), anyLong(), any(BigDecimal.class));

        verify(documentRepository).save(document);
    }

    private GoodsReceiptDocumentDto createTestDto() {
        GoodsReceiptDocumentDto dto = new GoodsReceiptDocumentDto();
        dto.setContractorId(100L);
        dto.setContractId(200L);
        dto.setWarehouseId(300L);
        dto.setDocumentDate(LocalDate.now());
        dto.setItems(List.of(GoodsReceiptItemDto.builder()
                .id(1L)
                .amount(new BigDecimal(1000))
                .price(new BigDecimal(1000))
                .productId(1L)
                .name("Product")
                .quantity(new BigDecimal(1000))
                .build()));
        return dto;
    }

    private GoodsReceiptDocument createTestEntity() {
        GoodsReceiptDocument doc = new GoodsReceiptDocument();
        doc.setId(1L);
        doc.setPosted(false);
        doc.setDocumentDate(LocalDate.now());
        doc.setItems(new ArrayList<>());
        return doc;
    }


}