package com.hospital.ControleHospital.infrastructure.entity;

import com.hospital.ControleHospital.domain.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity(name = "Quarto")
@Table(name = "quartos")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class QuartoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codigo;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne()
    @JoinColumn(name = "ala_id")
    private AlaEntity ala;
}
