package lk.uom.hotel_management_system_be.dto.reservation;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
//@NoArgsConstructor
//@AllArgsConstructor
//@Getter
//@Setter
public class CreateReservationListDTO {
    List<CreateReservationDTO> reservations;

    public CreateReservationListDTO() {
    }

    public CreateReservationListDTO(List<CreateReservationDTO> reservations) {
        this.reservations = reservations;
    }

    public List<CreateReservationDTO> getReservations() {
        return reservations;
    }

    public void setReservations(List<CreateReservationDTO> reservations) {
        this.reservations = reservations;
    }
}
