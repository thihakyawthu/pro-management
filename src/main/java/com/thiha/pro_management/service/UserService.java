package com.thiha.pro_management.service;

import com.thiha.pro_management.dto.UserDTO;

public interface UserService {

    UserDTO register(UserDTO userDTO);

    UserDTO login(String email, String password);

}
