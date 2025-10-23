package com.example.labwork4.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "app_requests")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ApplicationRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    Long id;
    String userName;
    String courseName;
    String commentary;
    String phone;
    boolean handled;
}
