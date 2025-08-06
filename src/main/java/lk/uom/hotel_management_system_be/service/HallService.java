package lk.uom.hotel_management_system_be.service;

import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.hall.CreateHallDTO;
import lk.uom.hotel_management_system_be.dto.hall.ResponseHallDTO;
import lk.uom.hotel_management_system_be.dto.hall.UpdateHallDTO;

import java.util.List;

public interface HallService {
    ResponseHallDTO save(CreateHallDTO hallDTO);
    ResponseHallDTO update(Long id, UpdateHallDTO hallDTO);
    ResponseHallDTO findById(Long id);
    List<ResponseHallDTO> findAll();
    ResponseHallDTO changeStatus(Long id, Status status);
}
