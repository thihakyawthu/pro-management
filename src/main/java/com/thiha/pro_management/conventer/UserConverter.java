package com.thiha.pro_management.conventer;

import com.thiha.pro_management.dto.UserDTO;
import com.thiha.pro_management.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserConverter {

    public UserEntity convertDTOtoEntity(UserDTO userDTO){
        UserEntity userEntity = new UserEntity();
        userEntity.setOwnerEmail(userDTO.getOwnerEmail());
        userEntity.setOwnerName(userDTO.getOwnerName());
        userEntity.setPassword(userDTO.getPassword());
        userEntity.setPhone(userDTO.getPhone());
        return userEntity;
    }

    public UserDTO convertEntitytoDTO(UserEntity userEntity){
        UserDTO userDto = new UserDTO();
        userDto.setId(userDto.getId());
        userDto.setOwnerEmail(userEntity.getOwnerEmail());
        userDto.setOwnerName(userEntity.getOwnerName());
        //userDto.setPassword(userEntity.getPassword());
        userDto.setPhone(userEntity.getPhone());
        return userDto;
    }
}
