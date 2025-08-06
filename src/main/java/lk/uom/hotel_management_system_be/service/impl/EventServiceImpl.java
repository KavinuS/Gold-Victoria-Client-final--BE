package lk.uom.hotel_management_system_be.service.impl;

import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.category.ResponseCategoryDTO;
import lk.uom.hotel_management_system_be.dto.event.CheckEventAvailabilityDTO;
import lk.uom.hotel_management_system_be.dto.event.CreateEventDTO;
import lk.uom.hotel_management_system_be.dto.event.ResponseEventDTO;
import lk.uom.hotel_management_system_be.dto.event.UpdateEventDTO;
import lk.uom.hotel_management_system_be.dto.hall.ResponseHallDTO;
import lk.uom.hotel_management_system_be.entity.CategoryEntity;
import lk.uom.hotel_management_system_be.entity.EventEntity;
import lk.uom.hotel_management_system_be.entity.HallEntity;
import lk.uom.hotel_management_system_be.repository.CategoryRepository;
import lk.uom.hotel_management_system_be.repository.EventRepository;
import lk.uom.hotel_management_system_be.repository.HallRepository;
import lk.uom.hotel_management_system_be.repository.ReservationRepository;
import lk.uom.hotel_management_system_be.service.EventService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EventServiceImpl implements EventService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private HallRepository hallRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public List<ResponseEventDTO> findByCategoryId(Long categoryId) {
        System.out.println("Category ID: " + categoryId);
        List<EventEntity> eventEntities = eventRepository.findByCategory_Id(categoryId);

        if (eventEntities.isEmpty()) {
            throw new RuntimeException("No events found for the given category");
        }

        List<ResponseEventDTO> responseEventDTOS = new ArrayList<>();

        for (EventEntity eventEntity : eventEntities) {
            ResponseEventDTO responseEventDTO = new ResponseEventDTO();
            responseEventDTO.setId(eventEntity.getId());
            responseEventDTO.setName(eventEntity.getName());
            responseEventDTO.setDescription(eventEntity.getDescription());
            responseEventDTO.setPerPersonPrice(eventEntity.getPerPersonPrice());
            responseEventDTO.setImageUrl(eventEntity.getImageUrl());

            ResponseHallDTO responseHallDTO = new ResponseHallDTO();
            responseHallDTO.setId(eventEntity.getHall().getId());
            responseHallDTO.setName(eventEntity.getHall().getName());
            responseHallDTO.setDescription(eventEntity.getHall().getDescription());
            responseHallDTO.setCapacity(eventEntity.getHall().getCapacity());
            responseHallDTO.setImageUrl(eventEntity.getHall().getImageUrl());

            responseEventDTO.setHall(responseHallDTO);

            responseEventDTOS.add(responseEventDTO);

        }

        return responseEventDTOS;
    }

    @Override
    public Boolean checkEventAvailability(Long eventId, CheckEventAvailabilityDTO checkEventAvailabilityDTO) {
        EventEntity event = eventRepository.findById(eventId).orElseThrow(() -> new RuntimeException("Event not found"));

        Boolean isAvailable = reservationRepository.checkAvailability(
                event.getId(),
                checkEventAvailabilityDTO.getCheckIn(),
                checkEventAvailabilityDTO.getCheckOut());

        return isAvailable;

    }

    @Override
    public ResponseEventDTO findById(Long id) {
        EventEntity eventEntity = eventRepository.findById(id).orElseThrow(() -> new RuntimeException("Event not found"));

        if (eventEntity.getStatus() == Status.INACTIVE) {
            throw new RuntimeException("Event not found");
        }

        ResponseEventDTO responseEventDTO = new ResponseEventDTO();
        responseEventDTO.setId(eventEntity.getId());
        responseEventDTO.setName(eventEntity.getName());
        responseEventDTO.setDescription(eventEntity.getDescription());
        responseEventDTO.setPerPersonPrice(eventEntity.getPerPersonPrice());
        responseEventDTO.setImageUrl(eventEntity.getImageUrl());

        ResponseHallDTO responseHallDTO = new ResponseHallDTO();
        responseHallDTO.setId(eventEntity.getHall().getId());
        responseHallDTO.setName(eventEntity.getHall().getName());
        responseHallDTO.setDescription(eventEntity.getHall().getDescription());
        responseHallDTO.setCapacity(eventEntity.getHall().getCapacity());
        responseHallDTO.setImageUrl(eventEntity.getHall().getImageUrl());

        ResponseCategoryDTO responseCategoryDTO = new ResponseCategoryDTO();
        responseCategoryDTO.setId(eventEntity.getCategory().getId());
        responseCategoryDTO.setName(eventEntity.getCategory().getName());
        responseCategoryDTO.setImageUrl(eventEntity.getCategory().getImageUrl());
        responseEventDTO.setCategory(responseCategoryDTO);

        responseEventDTO.setHall(responseHallDTO);

        return responseEventDTO;
    }

    @Override
    public ResponseEventDTO save(CreateEventDTO eventDTO) {
        EventEntity eventEntity = new EventEntity();
        eventEntity.setName(eventDTO.getName());
        eventEntity.setDescription(eventDTO.getDescription());
        eventEntity.setPerPersonPrice(eventDTO.getPerPersonPrice());
        eventEntity.setImageUrl(eventDTO.getImageUrl());

        Optional<CategoryEntity> findCategory = categoryRepository.findById(eventDTO.getCategoryId());

        if (findCategory.isPresent()) {
            eventEntity.setCategory(findCategory.get());
        } else {
            throw new RuntimeException("Category not found");
        }

        Optional<HallEntity> findHall = hallRepository.findById(eventDTO.getHallId());

        if (findHall.isPresent()) {
            eventEntity.setHall(findHall.get());
        } else {
            throw new RuntimeException("Hall not found");
        }

        eventEntity.setStatus(Status.ACTIVE);

        EventEntity savedEvent = eventRepository.save(eventEntity);

        ResponseEventDTO responseEventDTO = new ResponseEventDTO();
        responseEventDTO.setId(savedEvent.getId());
        responseEventDTO.setName(savedEvent.getName());
        responseEventDTO.setDescription(savedEvent.getDescription());
        responseEventDTO.setPerPersonPrice(savedEvent.getPerPersonPrice());
        responseEventDTO.setImageUrl(savedEvent.getImageUrl());


        ResponseHallDTO responseHallDTO = new ResponseHallDTO();
        responseHallDTO.setId(savedEvent.getHall().getId());
        responseHallDTO.setName(savedEvent.getHall().getName());
        responseHallDTO.setDescription(savedEvent.getHall().getDescription());
        responseHallDTO.setCapacity(savedEvent.getHall().getCapacity());
        responseHallDTO.setImageUrl(savedEvent.getHall().getImageUrl());
        responseEventDTO.setHall(responseHallDTO);

        ResponseCategoryDTO responseCategoryDTO = new ResponseCategoryDTO();
        responseCategoryDTO.setId(savedEvent.getCategory().getId());
        responseCategoryDTO.setName(savedEvent.getCategory().getName());
        responseCategoryDTO.setImageUrl(savedEvent.getCategory().getImageUrl());
        responseEventDTO.setCategory(responseCategoryDTO);
        return responseEventDTO;


    }

    @Override
    public ResponseEventDTO update(Long id, UpdateEventDTO eventDTO) {
        EventEntity eventEntity = eventRepository.findById(id).orElseThrow(() -> new RuntimeException("Event not found"));

        eventEntity.setName(eventDTO.getName());
        eventEntity.setDescription(eventDTO.getDescription());
        eventEntity.setPerPersonPrice(eventDTO.getPerPersonPrice());
        eventEntity.setImageUrl(eventDTO.getImageUrl());

        Optional<CategoryEntity> findCategory = categoryRepository.findById(eventDTO.getCategoryId());

        if (findCategory.isPresent()) {
            eventEntity.setCategory(findCategory.get());
        } else {
            throw new RuntimeException("Category not found");
        }

        Optional<HallEntity> findHall = hallRepository.findById(eventDTO.getHallId());

        if (findHall.isPresent()) {
            eventEntity.setHall(findHall.get());
        } else {
            throw new RuntimeException("Hall not found");
        }

        EventEntity updatedEvent = eventRepository.save(eventEntity);

        ResponseEventDTO responseEventDTO = new ResponseEventDTO();
        responseEventDTO.setId(updatedEvent.getId());
        responseEventDTO.setName(updatedEvent.getName());
        responseEventDTO.setDescription(updatedEvent.getDescription());
        responseEventDTO.setPerPersonPrice(updatedEvent.getPerPersonPrice());
        responseEventDTO.setImageUrl(updatedEvent.getImageUrl());

        ResponseHallDTO responseHallDTO = new ResponseHallDTO();
        responseHallDTO.setId(updatedEvent.getHall().getId());
        responseHallDTO.setName(updatedEvent.getHall().getName());
        responseHallDTO.setDescription(updatedEvent.getHall().getDescription());
        responseHallDTO.setCapacity(updatedEvent.getHall().getCapacity());
        responseHallDTO.setImageUrl(updatedEvent.getHall().getImageUrl());
        responseEventDTO.setHall(responseHallDTO);

        ResponseCategoryDTO responseCategoryDTO = new ResponseCategoryDTO();
        responseCategoryDTO.setId(updatedEvent.getCategory().getId());
        responseCategoryDTO.setName(updatedEvent.getCategory().getName());
        responseCategoryDTO.setImageUrl(updatedEvent.getCategory().getImageUrl());
        responseEventDTO.setCategory(responseCategoryDTO);

        return responseEventDTO;
    }

    @Override
    public ResponseEventDTO changeStatus(Long id, Status status) {
        EventEntity eventEntity = eventRepository.findById(id).orElseThrow(() -> new RuntimeException("Event not found"));

        if (status == Status.ACTIVE) {
            eventEntity.setStatus(Status.ACTIVE);
        } else {
            if (eventEntity.getReservations().isEmpty()) {
                eventEntity.setStatus(Status.INACTIVE);
            } else {
                throw new RuntimeException("Cannot deactivate event with existing reservations");
            }

        }

        EventEntity updatedEvent = eventRepository.save(eventEntity);

        ResponseEventDTO responseEventDTO = new ResponseEventDTO();
        responseEventDTO.setId(updatedEvent.getId());
        responseEventDTO.setName(updatedEvent.getName());
        responseEventDTO.setDescription(updatedEvent.getDescription());
        responseEventDTO.setPerPersonPrice(updatedEvent.getPerPersonPrice());
        responseEventDTO.setImageUrl(updatedEvent.getImageUrl());

        ResponseHallDTO responseHallDTO = new ResponseHallDTO();
        responseHallDTO.setId(updatedEvent.getHall().getId());
        responseHallDTO.setName(updatedEvent.getHall().getName());
        responseHallDTO.setDescription(updatedEvent.getHall().getDescription());
        responseHallDTO.setCapacity(updatedEvent.getHall().getCapacity());
        responseHallDTO.setImageUrl(updatedEvent.getHall().getImageUrl());
        responseEventDTO.setHall(responseHallDTO);

        ResponseCategoryDTO responseCategoryDTO = new ResponseCategoryDTO();
        responseCategoryDTO.setId(updatedEvent.getCategory().getId());
        responseCategoryDTO.setName(updatedEvent.getCategory().getName());
        responseCategoryDTO.setImageUrl(updatedEvent.getCategory().getImageUrl());
        responseEventDTO.setCategory(responseCategoryDTO);

        return responseEventDTO;
    }

    @Override
    public List<ResponseEventDTO> findAll() {
        List<EventEntity> eventEntities = eventRepository.findAll();

        if (eventEntities.isEmpty()) {
            throw new RuntimeException("No events found");
        }

        List<ResponseEventDTO> responseEventDTOS = new ArrayList<>();

        for (EventEntity eventEntity : eventEntities) {
            if (eventEntity.getStatus() == Status.INACTIVE) {
                continue;
            }
            ResponseEventDTO responseEventDTO = new ResponseEventDTO();
            responseEventDTO.setId(eventEntity.getId());
            responseEventDTO.setName(eventEntity.getName());
            responseEventDTO.setDescription(eventEntity.getDescription());
            responseEventDTO.setPerPersonPrice(eventEntity.getPerPersonPrice());
            responseEventDTO.setImageUrl(eventEntity.getImageUrl());

            ResponseHallDTO responseHallDTO = new ResponseHallDTO();
            responseHallDTO.setId(eventEntity.getHall().getId());
            responseHallDTO.setName(eventEntity.getHall().getName());
            responseHallDTO.setDescription(eventEntity.getHall().getDescription());
            responseHallDTO.setCapacity(eventEntity.getHall().getCapacity());
            responseHallDTO.setImageUrl(eventEntity.getHall().getImageUrl());

            ResponseCategoryDTO responseCategoryDTO = new ResponseCategoryDTO();
            responseCategoryDTO.setId(eventEntity.getCategory().getId());
            responseCategoryDTO.setName(eventEntity.getCategory().getName());
            responseCategoryDTO.setImageUrl(eventEntity.getCategory().getImageUrl());

            responseEventDTO.setHall(responseHallDTO);
            responseEventDTO.setCategory(responseCategoryDTO);

            responseEventDTOS.add(responseEventDTO);
        }

        return responseEventDTOS;
    }
}
