package lk.uom.hotel_management_system_be.controller;

import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.event.CheckEventAvailabilityDTO;
import lk.uom.hotel_management_system_be.dto.event.CreateEventDTO;
import lk.uom.hotel_management_system_be.dto.event.ResponseEventDTO;
import lk.uom.hotel_management_system_be.dto.event.UpdateEventDTO;
import lk.uom.hotel_management_system_be.dto.user.ResponseUserDTO;
import lk.uom.hotel_management_system_be.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class EventController {

    @Autowired
    private EventService eventService;

//    Admin End points
    @PostMapping()
    public ResponseEntity<?> save(@RequestBody CreateEventDTO eventDTO) {
        try {
            ResponseEventDTO response = eventService.save(eventDTO);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,@RequestBody UpdateEventDTO eventDTO) {
        try {
            ResponseEventDTO response = eventService.update(id, eventDTO);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        try {
            ResponseEventDTO response = eventService.findById(id);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @GetMapping()
    public ResponseEntity<?> findAll() {
        try {
            List<ResponseEventDTO> response = eventService.findAll();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @PatchMapping("/change-status/{id}")
    public ResponseEntity<?> changeStatus(@PathVariable Long id, @RequestParam Status status) {
        try {
            ResponseEventDTO response = eventService.changeStatus(id, status);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

//    Guest End points
    @GetMapping("/category/{id}")
    public ResponseEntity<?> findByCategoryId(@PathVariable Long id) {
        try {
            List<ResponseEventDTO> response = eventService.findByCategoryId(id);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @PostMapping("/check-availability/{eventId}")
    public ResponseEntity<?> checkEventAvailability(@PathVariable Long eventId, @RequestBody CheckEventAvailabilityDTO dto) {
        try {
            Boolean isAvailable = eventService.checkEventAvailability(eventId, dto);
            return ResponseEntity.ok(isAvailable);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

}
