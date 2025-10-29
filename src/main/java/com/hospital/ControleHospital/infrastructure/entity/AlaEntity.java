package com.hospital.ControleHospital.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity(name = "Ala")
@Table(name = "alas")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AlaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String especialidade;

    @ManyToOne
    @JoinColumn(name = "hospital_id")
    private HospitalEntity hospital;
}
