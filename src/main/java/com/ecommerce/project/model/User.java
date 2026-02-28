package com.ecommerce.project.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name= "users")
public class User {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private long id;

     @NotNull
     @Min(value = 3, message = "Name must contain at least 3 characters")
     @Max(value = 20, message = "Name must not exceed 20 characters")
     private String name;

     @NotNull
     @Email
     @Size(max = 50, message = "Email must not exceed 50 characters")
     private String email;

     @NotNull
     @Size(min=10,max = 50, message = "Email must not exceed 50 characters")

     private String password;

    public User(String email, String name, String password) {
        this.email = email;
        this.name = name;
        this.password = password;
    }
    @ManyToMany( cascade = {CascadeType.ALL},  fetch = FetchType.EAGER)
    @JoinTable(name="user_role",
            joinColumns = @JoinColumn(name= "user_id"),
            inverseJoinColumns = @JoinColumn(name= "roll_id")
    )
    private Set<Role> roles= new HashSet<>();

}
