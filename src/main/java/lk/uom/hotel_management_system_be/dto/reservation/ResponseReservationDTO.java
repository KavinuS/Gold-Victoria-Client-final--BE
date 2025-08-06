package lk.uom.hotel_management_system_be.dto.reservation;

import lk.uom.hotel_management_system_be.common.enums.MealOption;
import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.event.ResponseEventDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

//@AllArgsConstructor
//@NoArgsConstructor
//@Getter
//@Setter
public class ResponseReservationDTO {
    private Long id;
    private LocalDate resDate;
    private LocalTime resTime;
    private LocalDate checkInDate;
    private LocalTime checkInTime;
    private LocalDate checkOutDate;
    private LocalTime checkOutTime;
    private Integer headCount;
    private Float totalPrice;
    private MealOption mealOption;
    private String specialRequest;
    private ResponseEventDTO event;
    private Status status;

    public ResponseReservationDTO(Long id, LocalDate resDate, LocalTime resTime, LocalDate checkInDate, LocalTime checkInTime, LocalDate checkOutDate, LocalTime checkOutTime, Integer headCount, Float totalPrice, MealOption mealOption, String specialRequest, ResponseEventDTO event, Status status) {
        this.id = id;
        this.resDate = resDate;
        this.resTime = resTime;
        this.checkInDate = checkInDate;
        this.checkInTime = checkInTime;
        this.checkOutDate = checkOutDate;
        this.checkOutTime = checkOutTime;
        this.headCount = headCount;
        this.totalPrice = totalPrice;
        this.mealOption = mealOption;
        this.specialRequest = specialRequest;
        this.event = event;
        this.status = status;
    }

    public ResponseReservationDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getResDate() {
        return resDate;
    }

    public void setResDate(LocalDate resDate) {
        this.resDate = resDate;
    }

    public LocalTime getResTime() {
        return resTime;
    }

    public void setResTime(LocalTime resTime) {
        this.resTime = resTime;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalTime getCheckInTime() {
        return checkInTime;
    }

    public void setCheckInTime(LocalTime checkInTime) {
        this.checkInTime = checkInTime;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public LocalTime getCheckOutTime() {
        return checkOutTime;
    }

    public void setCheckOutTime(LocalTime checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    public Integer getHeadCount() {
        return headCount;
    }

    public void setHeadCount(Integer headCount) {
        this.headCount = headCount;
    }

    public Float getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Float totalPrice) {
        this.totalPrice = totalPrice;
    }

    public MealOption getMealOption() {
        return mealOption;
    }

    public void setMealOption(MealOption mealOption) {
        this.mealOption = mealOption;
    }

    public String getSpecialRequest() {
        return specialRequest;
    }

    public void setSpecialRequest(String specialRequest) {
        this.specialRequest = specialRequest;
    }

    public ResponseEventDTO getEvent() {
        return event;
    }

    public void setEvent(ResponseEventDTO event) {
        this.event = event;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
