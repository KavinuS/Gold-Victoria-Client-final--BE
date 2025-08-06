package lk.uom.hotel_management_system_be.controller;

import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.category.CreateCategoryDTO;
import lk.uom.hotel_management_system_be.dto.category.ResponseCategoryDTO;
import lk.uom.hotel_management_system_be.dto.hall.CreateHallDTO;
import lk.uom.hotel_management_system_be.dto.hall.ResponseHallDTO;
import lk.uom.hotel_management_system_be.dto.hall.UpdateHallDTO;
import lk.uom.hotel_management_system_be.service.HallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/halls")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class HallController {

    @Autowired
    private HallService hallService;

    // Admin End points
    @PostMapping()
    public ResponseEntity<?> save(@RequestBody CreateHallDTO dto) {
        try {
            ResponseHallDTO response = hallService.save(dto);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        try {
            ResponseHallDTO response = hallService.findById(id);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody UpdateHallDTO dto) {
        try {
            ResponseHallDTO response = hallService.update(id, dto);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @PatchMapping("/change-status/{id}")
    public ResponseEntity<?> changeStatus(@PathVariable Long id, @RequestParam Status status) {
        try {
            ResponseHallDTO response = hallService.changeStatus(id, status);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @GetMapping()
    public ResponseEntity<?> findAll() {
        try {
            List<ResponseHallDTO> response = hallService.findAll();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

}
