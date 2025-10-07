package by.delaidelo.tests.testworks.mappers;

import by.delaidelo.tests.testworks.domain.Product;
import by.delaidelo.tests.testworks.dto.ProductDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper extends MappableEntity<Product, ProductDto> {

    List<ProductDto> toDtoList(List<Product> entities);

    List<Product> toEntityList(List<ProductDto> dtos);

}
