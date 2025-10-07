package by.delaidelo.tests.testworks.services;

import by.delaidelo.tests.testworks.dao.GoodsReceiptItemRepository;
import by.delaidelo.tests.testworks.dao.ProductRepository;
import by.delaidelo.tests.testworks.domain.GoodsReceiptItem;
import by.delaidelo.tests.testworks.domain.Product;
import by.delaidelo.tests.testworks.dto.GoodsReceiptItemDto;
import by.delaidelo.tests.testworks.mappers.GoodsReceiptItemMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GoodsReceiptItemServiceTest {

    @InjectMocks
    private GoodsReceiptItemService service;

    @Mock
    private GoodsReceiptItemRepository itemRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private GoodsReceiptItemMapper itemMapper;

    @Test
    void shouldCreateItemSuccessfully() {
        GoodsReceiptItemDto dto = createTestDto();
        GoodsReceiptItem entity = createTestEntity();

        when(itemMapper.fromDto(dto)).thenReturn(entity);
        when(itemRepository.save(any())).thenReturn(entity);
        when(itemMapper.toDto(entity)).thenReturn(dto);

        GoodsReceiptItemDto result = service.create(dto);

        assertNotNull(result);
        assertEquals(dto.getProductId(), result.getProductId());
        assertEquals(dto.getAmount(), result.getAmount());
        verify(itemRepository).save(any());
    }

    private GoodsReceiptItemDto createTestDto() {
        return GoodsReceiptItemDto.builder()
                .productId(1L)
                .name("Test Product")
                .quantity(new BigDecimal("10"))
                .price(new BigDecimal("5"))
                .amount(new BigDecimal("50"))
                .build();
    }

    private Product createTestProduct() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Test Product");
        return product;
    }

    private GoodsReceiptItem createTestEntity() {
        GoodsReceiptItem item = new GoodsReceiptItem();
        item.setProduct(createTestProduct());
        item.setQuantity(new BigDecimal("10"));
        item.setPrice(new BigDecimal("5"));
        return item;
    }


}