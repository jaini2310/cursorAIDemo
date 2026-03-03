    package com.example.demo.Entity;

    import jakarta.persistence.*;
    import lombok.Getter;
    import lombok.Setter;

    @Setter
    @Getter
    @Entity
    @Table(name="admin")
    public class Admin {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false, unique = true, length = 45)
        private String email;

        @Column(nullable = false, length = 64)
        private String password;

    }
