package com.example.demo.Entity;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import lombok.Getter;
import lombok.Setter;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "users")
@Getter
@Setter
@XmlRootElement(name = "user")
@XmlAccessorType(XmlAccessType.FIELD)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 45)
    @XmlElement(name = "email")
    private String email;

    @Column(name = "first_name", nullable = false, length = 20)
    @XmlElement(name = "firstname")
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 20)
    @XmlElement(name = "lastname")
    private String lastName;

    @Column(nullable = false, length = 300)
    @XmlElement(name = "password")
    private String password;

    @Column(name = "role", nullable = false)
    @XmlElement(name = "role")
    private String role;
}