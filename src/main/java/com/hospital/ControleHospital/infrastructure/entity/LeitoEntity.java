package com.hospital.ControleHospital.infrastructure.entity;

import com.hospital.ControleHospital.domain.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity(name = "Leito")
@Table(name = "leitos")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LeitoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codigo;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "quarto_id")
    private QuartoEntity quarto;

    @OneToOne
    @JoinColumn(name = "paciente_id")
    private PacienteEntity paciente;
}
