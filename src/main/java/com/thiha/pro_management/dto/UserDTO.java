package com.thiha.pro_management.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;

    private String ownerName;

    private String ownerEmail;

    private String phone;

    private String password;
}
