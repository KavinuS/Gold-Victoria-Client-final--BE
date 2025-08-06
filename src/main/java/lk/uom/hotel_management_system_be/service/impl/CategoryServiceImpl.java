package lk.uom.hotel_management_system_be.service.impl;

import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.category.CreateCategoryDTO;
import lk.uom.hotel_management_system_be.dto.category.ResponseCategoryDTO;
import lk.uom.hotel_management_system_be.dto.category.UpdateCategoryDTO;
import lk.uom.hotel_management_system_be.entity.CategoryEntity;
import lk.uom.hotel_management_system_be.repository.CategoryRepository;
import lk.uom.hotel_management_system_be.service.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public List<ResponseCategoryDTO> findAll() {
        List<CategoryEntity> allData = categoryRepository.findAll();

        return allData.stream()
                .filter(category -> category.getStatus() == Status.ACTIVE)
                .map(category -> mapper.map(category, ResponseCategoryDTO.class))
                .toList();
    }

    @Override
    public ResponseCategoryDTO findById(Long id) {
        CategoryEntity category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (category.getStatus() != Status.ACTIVE) {
            throw new RuntimeException("Category is not active");
        }

        return mapper.map(category, ResponseCategoryDTO.class);
    }

    @Override
    public ResponseCategoryDTO save(CreateCategoryDTO categoryDTO) {
        CategoryEntity category = mapper.map(categoryDTO, CategoryEntity.class);
        category.setStatus(Status.ACTIVE);
        CategoryEntity savedCategory = categoryRepository.save(category);

        return mapper.map(savedCategory, ResponseCategoryDTO.class);
    }

    @Override
    public ResponseCategoryDTO update(Long id, UpdateCategoryDTO categoryDTO) {
        CategoryEntity category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (category.getStatus() != Status.ACTIVE) {
            throw new RuntimeException("Category is not active");
        }

        category.setName(categoryDTO.getName());
        category.setImageUrl(categoryDTO.getImageUrl());

        CategoryEntity updatedCategory = categoryRepository.save(category);

        return mapper.map(updatedCategory, ResponseCategoryDTO.class);
    }

    @Override
    public ResponseCategoryDTO changeStatus(Long id, Status status) {
        CategoryEntity category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (status.equals(Status.INACTIVE)){
            if (category.getEvents().isEmpty()) {
                category.setStatus(status);
            } else {
                throw new RuntimeException("Cannot deactivate category with existing events");
            }
        }

        CategoryEntity updatedCategory = categoryRepository.save(category);

        return mapper.map(updatedCategory, ResponseCategoryDTO.class);
    }
}
