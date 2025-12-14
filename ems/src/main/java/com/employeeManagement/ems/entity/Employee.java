package com.employeeManagement.ems.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter // helps to create the getter methods for all the default properties
@Setter // helps to create the setter methods for all the default properties
@NoArgsConstructor // will generate a constructor with no parameters.
@AllArgsConstructor
@Entity // It marks a Java class as a JPA entity, meaning it represents a table in your database.
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "email_id", nullable = false, unique = true)
    private String email;
}
