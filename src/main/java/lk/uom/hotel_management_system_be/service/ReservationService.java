package lk.uom.hotel_management_system_be.service;

import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.reservation.CreateReservationDTO;
import lk.uom.hotel_management_system_be.dto.reservation.CreateReservationListDTO;
import lk.uom.hotel_management_system_be.dto.reservation.ResponseReservationDTO;

import java.util.List;

public interface ReservationService {

    List<ResponseReservationDTO> create(CreateReservationListDTO createReservationDTO);

    ResponseReservationDTO findById(Long id);

    List<ResponseReservationDTO> findAll();

    ResponseReservationDTO changeStatus(Long id, Status status);

    List<ResponseReservationDTO> findAllByUserId(Long userId);
}
