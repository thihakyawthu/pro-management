package com.thiha.pro_management.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserDTO {
    private Long id;

    private String ownerName;

    @NotNull(message = "Owner Email is mandatory")
    @Size(min = 5, max = 50, message = "Owner Email should be between 5 to 50")
    @NotEmpty(message = "Owner Email cannot be Empty")
    private String ownerEmail;

    private String phone;

    @NotNull(message = "Password cannot be null")
    @NotEmpty(message = "Password cannot be Empty")
    private String password;

    private String houseNo;
    private String street;
    private String city;
    private String postalCode;
    private String country;
}
