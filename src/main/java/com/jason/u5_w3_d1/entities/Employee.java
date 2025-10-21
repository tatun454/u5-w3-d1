package com.jason.u5_w3_d1.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String name;
    private String surname;
    private String email;

    // URL dell'immagine profilo (opzionale)
    @Column(name = "avatar_url")
    private String avatarUrl;


    private String password;

}
