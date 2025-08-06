package lk.uom.hotel_management_system_be.service;

import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.category.CreateCategoryDTO;
import lk.uom.hotel_management_system_be.dto.category.ResponseCategoryDTO;
import lk.uom.hotel_management_system_be.dto.category.UpdateCategoryDTO;

import java.util.List;

public interface CategoryService {

    List<ResponseCategoryDTO> findAll();
    ResponseCategoryDTO findById(Long id);
    ResponseCategoryDTO save(CreateCategoryDTO categoryDTO);
    ResponseCategoryDTO update(Long id, UpdateCategoryDTO categoryDTO);
    ResponseCategoryDTO changeStatus(Long id, Status status);
}
