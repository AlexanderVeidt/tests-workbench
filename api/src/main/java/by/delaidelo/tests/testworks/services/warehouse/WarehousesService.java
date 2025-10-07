package by.delaidelo.tests.testworks.services.warehouse;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import by.delaidelo.tests.testworks.dao.WarehouseRepository;
import by.delaidelo.tests.testworks.dto.WarehouseDto;
import by.delaidelo.tests.testworks.mappers.WarehouseMapper;
import jakarta.validation.constraints.NotNull;

@Service
public class WarehousesService {
    private final WarehouseRepository warehouseRepository;
    private final WarehouseMapper mapper;
    
    public WarehousesService(WarehouseRepository warehouseRepository, WarehouseMapper mapper) {
        this.warehouseRepository = warehouseRepository;
        this.mapper = mapper;
    }

    public Page<WarehouseDto> findWarehouses(String query, Pageable pageable) {
        return warehouseRepository.findByTitleContainingIgnoreCase(query, pageable)
                .map(mapper::toDto);
    }

    @Transactional
    public Long create(WarehouseDto dto) {
        final var w = mapper.fromDto(dto);
        warehouseRepository.save(w);
        return w.getId();
    }

    @Transactional
    public void update(@NotNull Long id, @NotNull WarehouseDto dto) {
        final var warehouse = warehouseRepository.findById(id).orElseThrow();
        mapper.update(warehouse, dto);
        warehouseRepository.save(warehouse);
    }

    @Transactional
    public void switchState(@NotNull Long id) {
        final var warehouse = warehouseRepository.findById(id).orElseThrow();
        warehouse.setEnabled(!warehouse.isEnabled());
    }

    @Transactional
    public void delete(@NotNull Long id) {
        final var warehouse = warehouseRepository.findById(id).orElseThrow();
        warehouseRepository.delete(warehouse);
    }

    public WarehouseDto findById(Long id) {
        return warehouseRepository.findById(id)
            .map(mapper::toDto)
            .orElseThrow();
    }
}
