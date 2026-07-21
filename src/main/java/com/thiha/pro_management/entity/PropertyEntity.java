package com.thiha.pro_management.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PROPERTY_TABLE")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PropertyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "PROPERTY_TITLE", nullable = false)
    private String title;

    private String description;

//    private String ownerName;
//
//    @Column(name = "EMAIL", nullable = false)
//    private String ownerEmail;
    private Double price;
    private String address;
}
