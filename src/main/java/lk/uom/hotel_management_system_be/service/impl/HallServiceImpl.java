package lk.uom.hotel_management_system_be.service.impl;

import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.hall.CreateHallDTO;
import lk.uom.hotel_management_system_be.dto.hall.ResponseHallDTO;
import lk.uom.hotel_management_system_be.dto.hall.UpdateHallDTO;
import lk.uom.hotel_management_system_be.entity.HallEntity;
import lk.uom.hotel_management_system_be.repository.HallRepository;
import lk.uom.hotel_management_system_be.service.HallService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HallServiceImpl implements HallService {

    @Autowired
    private ModelMapper mapper;

    @Autowired
    private HallRepository hallRepository;

    @Override
    public ResponseHallDTO save(CreateHallDTO hallDTO) {
        HallEntity hallEntity = mapper.map(hallDTO, HallEntity.class);
        hallEntity.setStatus(Status.ACTIVE);
        hallEntity = hallRepository.save(hallEntity);

        return mapper.map(hallEntity, ResponseHallDTO.class);
    }

    @Override
    public ResponseHallDTO update(Long id, UpdateHallDTO hallDTO) {
        HallEntity hallEntity = hallRepository.findById(id).orElseThrow(() -> new RuntimeException("Hall not found"));

        if (hallEntity.getStatus() != Status.ACTIVE) {
            throw new RuntimeException("Hall not found");
        }

        hallEntity.setName(hallDTO.getName());
        hallEntity.setDescription(hallDTO.getDescription());
        hallEntity.setCapacity(hallDTO.getCapacity());
        hallEntity.setImageUrl(hallDTO.getImageUrl());

        hallEntity = hallRepository.save(hallEntity);

        return mapper.map(hallEntity, ResponseHallDTO.class);
    }

    @Override
    public ResponseHallDTO findById(Long id) {
        HallEntity hallEntity = hallRepository.findById(id).orElseThrow(() -> new RuntimeException("Hall not found"));

        if (hallEntity.getStatus() != Status.ACTIVE) {
            throw new RuntimeException("Hall not found");
        }

        return mapper.map(hallEntity, ResponseHallDTO.class);
    }

    @Override
    public List<ResponseHallDTO> findAll() {
        List<HallEntity> hallEntities = hallRepository.findAll();

        if (hallEntities.isEmpty()) {
            throw new RuntimeException("No halls found");
        }

        return hallEntities.stream()
                .filter(hallEntity -> hallEntity.getStatus() == Status.ACTIVE)
                .map(hallEntity -> mapper.map(hallEntity, ResponseHallDTO.class))
                .toList();
    }

    @Override
    public ResponseHallDTO changeStatus(Long id, Status status) {
        HallEntity hallEntity = hallRepository.findById(id).orElseThrow(() -> new RuntimeException("Hall not found"));

        if (hallEntity.getStatus() != Status.ACTIVE) {
            throw new RuntimeException("Hall not found");
        }

       if (status.equals(Status.INACTIVE)) {
           if (hallEntity.getEvents().isEmpty()) {
                hallEntity.setStatus(Status.INACTIVE);
                hallEntity = hallRepository.save(hallEntity);
              } else {
                throw new RuntimeException("Cannot change status to INACTIVE. Hall has events.");
           }
       }

        return mapper.map(hallEntity, ResponseHallDTO.class);
    }
}
