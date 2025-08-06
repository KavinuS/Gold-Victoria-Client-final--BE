package lk.uom.hotel_management_system_be.dto.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

//@AllArgsConstructor
//@NoArgsConstructor
//@Getter
//@Setter
public class CheckEventAvailabilityDTO {
    private LocalDate checkIn;
    private LocalDate checkOut;

    public CheckEventAvailabilityDTO() {
    }

    public CheckEventAvailabilityDTO(LocalDate checkIn, LocalDate checkOut) {
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDate checkIn) {
        this.checkIn = checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDate checkOut) {
        this.checkOut = checkOut;
    }
}
