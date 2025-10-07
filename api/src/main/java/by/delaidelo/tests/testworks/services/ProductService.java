package by.delaidelo.tests.testworks.services;

import by.delaidelo.tests.testworks.dao.ProductRepository;
import by.delaidelo.tests.testworks.domain.Product;
import by.delaidelo.tests.testworks.dto.ProductDto;
import by.delaidelo.tests.testworks.mappers.ProductMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Transactional(readOnly = true)
@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public List<ProductDto> getAll() {
        List<Product> products = productRepository.findAll();
        return productMapper.toDtoList(products);
    }

    public ProductDto getById(@NotNull Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found: " + id));
        return productMapper.toDto(product);
    }

    @Transactional
    public ProductDto create(@NotNull ProductDto dto) {
        Product entity = productMapper.fromDto(dto);
        Product saved = productRepository.save(entity);
        return productMapper.toDto(saved);
    }

    @Transactional
    public ProductDto update(@NotNull Long id, @NotNull ProductDto dto) {
        if (!id.equals(dto.getId())) {
            throw new IllegalArgumentException("Несовпадение id в URL и теле запроса");
        }
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Продукт не найден: id=" + id));

        productMapper.update(existing, dto);
        Product saved = productRepository.save(existing);
        return productMapper.toDto(saved);
    }

    @Transactional
    public void delete(@NotNull Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Продукт не найден: id=" + id));
        productRepository.delete(product);
    }


}