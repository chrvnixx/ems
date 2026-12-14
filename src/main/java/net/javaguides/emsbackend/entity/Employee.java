package net.javaguides.emsbackend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name="last_Name")
    private String lastName;

    @Column(name="email_id", nullable = false, unique = true)
    private String email;
}
