package com.thiha.pro_management.service.impl;

import com.thiha.pro_management.conventer.UserConverter;
import com.thiha.pro_management.dto.UserDTO;
import com.thiha.pro_management.entity.UserEntity;
import com.thiha.pro_management.repository.UserRepository;
import com.thiha.pro_management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserConverter userConverter;

    @Override
    public UserDTO register(UserDTO userDTO) {

        UserEntity userEntity = userConverter.convertDTOtoEntity(userDTO);
        userRepository.save(userEntity);
        userDTO = userConverter.convertEntitytoDTO(userEntity);
        return userDTO;
    }

    @Override
    public UserDTO login(String email, String password) {
        return null;
    }
}
