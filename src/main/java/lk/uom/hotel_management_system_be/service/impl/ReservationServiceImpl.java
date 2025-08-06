package lk.uom.hotel_management_system_be.service.impl;

import jakarta.transaction.Transactional;
import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.category.ResponseCategoryDTO;
import lk.uom.hotel_management_system_be.dto.event.ResponseEventDTO;
import lk.uom.hotel_management_system_be.dto.hall.ResponseHallDTO;
import lk.uom.hotel_management_system_be.dto.reservation.CreateReservationDTO;
import lk.uom.hotel_management_system_be.dto.reservation.CreateReservationListDTO;
import lk.uom.hotel_management_system_be.dto.reservation.ResponseReservationDTO;
import lk.uom.hotel_management_system_be.entity.EventEntity;
import lk.uom.hotel_management_system_be.entity.HallEntity;
import lk.uom.hotel_management_system_be.entity.ReservationEntity;
import lk.uom.hotel_management_system_be.entity.UserEntity;
import lk.uom.hotel_management_system_be.repository.*;
import lk.uom.hotel_management_system_be.service.ReservationService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationServiceImpl implements ReservationService {
    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional
    public List<ResponseReservationDTO> create(CreateReservationListDTO createReservationDTOList) {
        List<ResponseReservationDTO> responseList = new ArrayList<>();

        for (CreateReservationDTO createReservationDTO : createReservationDTOList.getReservations()) {

        UserEntity findUser = userRepository.findById(createReservationDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (findUser.getStatus() == Status.INACTIVE) {
            throw new RuntimeException("User not found");
        }

        EventEntity findEvent = eventRepository.findById(createReservationDTO.getEventId())
                .orElseThrow(() -> new RuntimeException("Event not found"));

        if (findEvent.getStatus() == Status.INACTIVE) {
            throw new RuntimeException("Event not found");
        }

        Boolean isAvailable = reservationRepository.checkAvailability(
                createReservationDTO.getEventId(),
                createReservationDTO.getCheckInDate(),
                createReservationDTO.getCheckOutDate()
        );

            System.out.println("Check availability: " + isAvailable);

        if (!isAvailable) {
            throw new RuntimeException("Event is not available for the selected date range");
        }

        if (!checkValidHeadCount(findEvent.getId(), createReservationDTO.getHeadCount())) {
            throw new RuntimeException("Head count exceeds hall capacity");
        }

        Float totalPrice = calculateTotalPrice(findEvent.getId(), createReservationDTO.getHeadCount());
        LocalDate resDate = LocalDate.now();
        LocalTime resTime = LocalTime.now();

        ReservationEntity reservationEntity = new ReservationEntity();
        reservationEntity.setResDate(resDate);
        reservationEntity.setResTime(resTime);
        reservationEntity.setCheckInDate(createReservationDTO.getCheckInDate());
        reservationEntity.setCheckInTime(createReservationDTO.getCheckInTime());
        reservationEntity.setCheckOutDate(createReservationDTO.getCheckOutDate());
        reservationEntity.setCheckOutTime(createReservationDTO.getCheckOutTime());
        reservationEntity.setHeadCount(createReservationDTO.getHeadCount());
        reservationEntity.setTotalPrice(totalPrice);
        reservationEntity.setMealOption(createReservationDTO.getMealOption());
        reservationEntity.setSpecialRequest(createReservationDTO.getSpecialRequest());
        reservationEntity.setEvent(findEvent);
        reservationEntity.setUser(findUser);
        reservationEntity.setStatus(Status.ACTIVE);

        ReservationEntity savedReservation = reservationRepository.save(reservationEntity);
        ResponseReservationDTO response = mapToResponseReservationDTO(savedReservation);
        responseList.add(response);
        }

        return responseList;

    }

    @Override
    public ResponseReservationDTO findById(Long id) {
        ReservationEntity reservationEntity = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        return mapToResponseReservationDTO(reservationEntity);
    }

    @Override
    public List<ResponseReservationDTO> findAll() {
        List<ReservationEntity> reservationEntities = reservationRepository.findAll();
        return reservationEntities.stream()
                .map(this::mapToResponseReservationDTO)
                .toList();
    }

    @Override
    public ResponseReservationDTO changeStatus(Long id, Status status) {
        ReservationEntity reservationEntity = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        if (reservationEntity.getStatus() == Status.INACTIVE) {
            throw new RuntimeException("Already cancelled");
        }

        reservationEntity.setStatus(status);
        ReservationEntity updatedReservation = reservationRepository.save(reservationEntity);
        return mapToResponseReservationDTO(updatedReservation);
    }

    @Override
    public List<ResponseReservationDTO> findAllByUserId(Long userId) {
        UserEntity findUser = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (findUser.getStatus() == Status.INACTIVE) {
            throw new RuntimeException("User not found");
        }

        List<ReservationEntity> reservationEntities = reservationRepository.findAllByUserId(userId);
        return reservationEntities.stream()
                .map(this::mapToResponseReservationDTO)
                .toList();
    }


    //    Helper methods
    private boolean checkValidHeadCount(Long eventId, Integer headCount) {
        EventEntity findEvent = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        if (findEvent.getStatus() == Status.INACTIVE) {
            throw new RuntimeException("Event not found");
        }

        HallEntity hall = findEvent.getHall();
        Integer capacity = hall.getCapacity();

        if (capacity < headCount) {
            return false;
        }

        return true;
    }

    private Float calculateTotalPrice(Long eventId, Integer headCount) {
        EventEntity findEvent = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        if (findEvent.getStatus() == Status.INACTIVE) {
            throw new RuntimeException("Event not found");
        }

        Float perPersonPrice = findEvent.getPerPersonPrice();

        return headCount * perPersonPrice;
    }

    private ResponseReservationDTO mapToResponseReservationDTO(ReservationEntity reservationEntity) {
        ResponseReservationDTO response = new ResponseReservationDTO();
        response.setId(reservationEntity.getId());
        response.setResDate(reservationEntity.getResDate());
        response.setResTime(reservationEntity.getResTime());
        response.setCheckInDate(reservationEntity.getCheckInDate());
        response.setCheckInTime(reservationEntity.getCheckInTime());
        response.setCheckOutDate(reservationEntity.getCheckOutDate());
        response.setCheckOutTime(reservationEntity.getCheckOutTime());
        response.setHeadCount(reservationEntity.getHeadCount());
        response.setTotalPrice(reservationEntity.getTotalPrice());
        response.setMealOption(reservationEntity.getMealOption());
        response.setSpecialRequest(reservationEntity.getSpecialRequest());

        ResponseEventDTO eventDTO = new ResponseEventDTO();
        eventDTO.setId(reservationEntity.getEvent().getId());
        eventDTO.setName(reservationEntity.getEvent().getName());
        eventDTO.setDescription(reservationEntity.getEvent().getDescription());
        eventDTO.setPerPersonPrice(reservationEntity.getEvent().getPerPersonPrice());
        eventDTO.setImageUrl(reservationEntity.getEvent().getImageUrl());

        ResponseHallDTO hallDTO = new ResponseHallDTO();
        hallDTO.setId(reservationEntity.getEvent().getHall().getId());
        hallDTO.setName(reservationEntity.getEvent().getHall().getName());
        hallDTO.setCapacity(reservationEntity.getEvent().getHall().getCapacity());
        hallDTO.setImageUrl(reservationEntity.getEvent().getHall().getImageUrl());

        ResponseCategoryDTO categoryDTO = new ResponseCategoryDTO();
        categoryDTO.setId(reservationEntity.getEvent().getCategory().getId());
        categoryDTO.setName(reservationEntity.getEvent().getCategory().getName());
        categoryDTO.setImageUrl(reservationEntity.getEvent().getCategory().getImageUrl());

        eventDTO.setHall(hallDTO);
        eventDTO.setCategory(categoryDTO);

        response.setEvent(eventDTO);
        response.setStatus(reservationEntity.getStatus());

        return response;
    }

}
