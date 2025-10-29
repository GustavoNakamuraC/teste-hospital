package com.hospital.ControleHospital.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity(name = "Hospital")
@Table(name = "hospitais")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class HospitalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
}
