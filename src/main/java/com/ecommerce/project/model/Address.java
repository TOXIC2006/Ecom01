package com.ecommerce.project.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name ="address")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "address_id")
    private long id;

    @NotBlank
    @Size(min=5, message = " street name must be 5 character")
    private String street;

    @NotBlank
    @Size(min=5, message = " building Name name must be 5 character")
    private  String buildingName;

    @NotBlank
    @Size(min=4, message = " city Name name must be 4 character")
    private String city_name;


    @NotBlank
    @Size(min=3, message = " state Name name must be 3 character")
    private String State;


    @NotBlank
    @Size(min=3, message = " country Name name must be 3 character")
    private String country;

    @NotBlank
    @Size(min=6, message = "  Pin_code  must be 6 character")
    private String Pincode;

     @ToString.Exclude
    @ManyToMany(mappedBy = "addressList")
    private List<User> userList= new ArrayList<>();

    public Address(String street, String buildingName, String city_name, String state, String country, String pincode) {
        this.street = street;
        this.buildingName = buildingName;
        this.city_name = city_name;
        State = state;
        this.country = country;
        Pincode = pincode;
    }
}
