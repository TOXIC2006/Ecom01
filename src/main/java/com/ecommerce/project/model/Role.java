package com.ecommerce.project.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.extern.apachecommons.CommonsLog;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "roles")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rollid")
     private  long rollid;

     @Column(length = 20,name="rollname")
     @Enumerated(EnumType.STRING)
     @ToString.Exclude
    private approle approle;

    public Role(approle approle) {
        this.approle = approle;
    }
}

