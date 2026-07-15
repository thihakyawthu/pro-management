package com.thiha.pro_management.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PropertyDTO {

    private Long id;
    private String title;
    private String description;
    private String ownerName;
    private String ownerEmail;
    private Double price;
    private String address;

//    public String getTitle() {
//        return title;
//    }
//
//    public PropertyDto setTitle(String title) {
//        this.title = title;
//        return this;
//    }
//
//    public String getDescription() {
//        return description;
//    }
//
//    public PropertyDto setDescription(String description) {
//        this.description = description;
//        return this;
//    }
//
//    public String getOwnerName() {
//        return ownerName;
//    }
//
//    public PropertyDto setOwnerName(String ownerName) {
//        this.ownerName = ownerName;
//        return this;
//    }
//
//    public String getOwnerEmail() {
//        return ownerEmail;
//    }
//
//    public PropertyDto setOwnerEmail(String ownerEmail) {
//        this.ownerEmail = ownerEmail;
//        return this;
//    }
//
//    public Double getPrice() {
//        return price;
//    }
//
//    public PropertyDto setPrice(Double price) {
//        this.price = price;
//        return this;
//    }
//
//    public String getAddress() {
//        return address;
//    }
//
//    public PropertyDto setAddress(String address) {
//        this.address = address;
//        return this;
//    }
}
