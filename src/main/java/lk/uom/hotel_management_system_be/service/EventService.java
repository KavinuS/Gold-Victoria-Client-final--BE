package lk.uom.hotel_management_system_be.service;

import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.event.CheckEventAvailabilityDTO;
import lk.uom.hotel_management_system_be.dto.event.CreateEventDTO;
import lk.uom.hotel_management_system_be.dto.event.ResponseEventDTO;
import lk.uom.hotel_management_system_be.dto.event.UpdateEventDTO;

import java.util.List;

public interface EventService {

    List<ResponseEventDTO> findByCategoryId(Long categoryId);
    Boolean checkEventAvailability(Long eventId, CheckEventAvailabilityDTO checkEventAvailabilityDTO);

    ResponseEventDTO findById(Long id);
    ResponseEventDTO save(CreateEventDTO eventDTO);
    ResponseEventDTO update(Long id, UpdateEventDTO eventDTO);
    ResponseEventDTO changeStatus(Long id, Status status);
    List<ResponseEventDTO> findAll();
}
