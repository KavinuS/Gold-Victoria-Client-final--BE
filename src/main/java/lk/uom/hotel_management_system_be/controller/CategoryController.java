package lk.uom.hotel_management_system_be.controller;

import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.category.CreateCategoryDTO;
import lk.uom.hotel_management_system_be.dto.category.ResponseCategoryDTO;
import lk.uom.hotel_management_system_be.dto.category.UpdateCategoryDTO;
import lk.uom.hotel_management_system_be.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // Admin End points
    @PostMapping()
    public ResponseEntity<?> save(@RequestBody CreateCategoryDTO dto) {
        try {
            ResponseCategoryDTO response = categoryService.save(dto);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        try {
            ResponseCategoryDTO response = categoryService.findById(id);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody UpdateCategoryDTO dto) {
        try {
            ResponseCategoryDTO response = categoryService.update(id, dto);
            return ResponseEntity.ok(response);
        } catch (Exception e) {

            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @PatchMapping("/change-status/{id}")
    public ResponseEntity<?> changeStatus(@PathVariable Long id, @RequestParam Status status) {
        try {
            ResponseCategoryDTO response = categoryService.changeStatus(id, status);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    // Admin & Guest End points
    @GetMapping()
    public ResponseEntity<?> findAll() {
        try {
            List<ResponseCategoryDTO> response = categoryService.findAll();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

}
