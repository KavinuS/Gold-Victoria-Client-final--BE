package lk.uom.hotel_management_system_be.service;

import jakarta.validation.Valid;
import lk.uom.hotel_management_system_be.common.enums.Status;
import lk.uom.hotel_management_system_be.dto.user.SignInDTO;
import lk.uom.hotel_management_system_be.dto.user.SignUpDTO;
import lk.uom.hotel_management_system_be.dto.user.ResponseUserDTO;
import lk.uom.hotel_management_system_be.dto.user.UpdateUserDTO;

public interface UserService {

    ResponseUserDTO signUp(SignUpDTO signUpDTO);

    ResponseUserDTO findById(Long id);

    ResponseUserDTO updateUser(Long id, UpdateUserDTO createUserDTO);

    void changeStatus(Long id, Status status);

    ResponseUserDTO signIn(SignInDTO dto);
}
