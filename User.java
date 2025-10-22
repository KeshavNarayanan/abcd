package com.customer.demo.entities;

import com.customer.demo.entities.enums.Role;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username; // can be email or ID

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role; // CUSTOMER / MAKER / CHECKER

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Customer customer;

    // getters & setters
}
