package lk.uom.hotel_management_system_be.service.impl;

import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.user.SignInDTO;
import lk.uom.hotel_management_system_be.dto.user.SignUpDTO;
import lk.uom.hotel_management_system_be.dto.user.ResponseUserDTO;
import lk.uom.hotel_management_system_be.dto.user.UpdateUserDTO;
import lk.uom.hotel_management_system_be.entity.UserEntity;
import lk.uom.hotel_management_system_be.repository.UserRepository;
import lk.uom.hotel_management_system_be.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public ResponseUserDTO signUp(SignUpDTO signUpDTO) {
        if (!userRepository.findByEmail(signUpDTO.getEmail()).isEmpty()) {
            throw new RuntimeException("User already exists with this email");
        }

        UserEntity userEntity = mapper.map(signUpDTO, UserEntity.class);
        userEntity.setStatus(Status.ACTIVE);
        userRepository.save(userEntity);
        return mapper.map(userEntity, ResponseUserDTO.class);
    }

    @Override
    public ResponseUserDTO findById(Long id) {
        return userRepository.findById(id)
                .filter(user -> user.getStatus() == Status.ACTIVE)
                .map(user -> mapper.map(user, ResponseUserDTO.class))
                .orElseThrow(() -> new RuntimeException("Active user not found"));
    }

    @Override
    public ResponseUserDTO updateUser(Long id, UpdateUserDTO updateUserDTO) {
        UserEntity userEntity = userRepository.findById(id)
                .filter(user -> user.getStatus() == Status.ACTIVE)
                .orElseThrow(() -> new RuntimeException("Active user not found"));

        userEntity.setUsername(updateUserDTO.getUsername());
        userEntity.setContact(updateUserDTO.getContact());
        userEntity.setImageUrl(updateUserDTO.getImageUrl());

        return mapper.map(userRepository.save(userEntity), ResponseUserDTO.class);
    }

    @Override
    public void changeStatus(Long id, Status status) {
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        userEntity.setStatus(status);
        userRepository.save(userEntity);
    }

    @Override
    public ResponseUserDTO signIn(SignInDTO dto) {
        UserEntity userEntity = userRepository.findByEmail(dto.getEmail())
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!userEntity.getPassword().equals(dto.getPassword())) {
            throw new RuntimeException("Invalid Username or password");
        }

        return mapper.map(userEntity, ResponseUserDTO.class);
    }
}
