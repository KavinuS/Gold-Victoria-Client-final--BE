package lk.uom.hotel_management_system_be.controller;

import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.reservation.CreateReservationListDTO;
import lk.uom.hotel_management_system_be.dto.reservation.ResponseReservationDTO;
import lk.uom.hotel_management_system_be.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reservations")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    // Guest End points
    @PostMapping()
    public ResponseEntity<?> create(@RequestBody CreateReservationListDTO dto) {
        try {
            List<ResponseReservationDTO> response = reservationService.create(dto);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        try {
            ResponseReservationDTO response = reservationService.findById(id);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @PatchMapping("/change-status/{id}")
    public ResponseEntity<?> changeStatus(@PathVariable Long id, @RequestParam Status status) {
        try {
            ResponseReservationDTO response = reservationService.changeStatus(id, status);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @GetMapping("/find-my/{userId}")
    public ResponseEntity<?> findMyReservations(@PathVariable Long userId){
        try {
            return ResponseEntity.ok(reservationService.findAllByUserId(userId));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

   // Admin End points
    @GetMapping()
    public ResponseEntity<?> findAll() {
        try {
            return ResponseEntity.ok(reservationService.findAll());
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }


}
