package com.ecommerce.project.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.engine.internal.Cascade;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name= "users" ,uniqueConstraints = {
        @UniqueConstraint(columnNames = "name"),
        @UniqueConstraint(columnNames = "email")
})

public class User {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     @Column(name = "user_id")
     private long id;

     @NotNull
     @Size(min = 3, max = 20, message = "Name must contain between 3 and 20 characters")
     @Column(name = "name")
     private String name;

     @NotNull
     @Email
     @Size(max = 50, message = "Email must not exceed 50 characters")
     @Column(name = "email")
     private String email;

     @NotNull
     @Size(min=10,max = 50, message = "Password must be between 10 and 50 characters")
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


    @ToString.Exclude
    @OneToMany(mappedBy = "user",cascade = {CascadeType.ALL}
            ,orphanRemoval = true)
    private Set<Product> products = new HashSet<>();

    // Removed accidental self-referencing 'user' field (seller_id) which caused mapping confusion


    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "user_address",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "address_id")
    )
    private List<Address> addressList = new ArrayList<>();
}
