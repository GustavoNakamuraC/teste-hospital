package com.hospital.ControleHospital.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity(name = "LogInternacao")
@Table(name = "logs_internacao")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LogInternacaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "leito_id")
    private LeitoEntity leito;

    @ManyToOne
    @JoinColumn(name = "paciente_id")
    private PacienteEntity paciente;

    private LocalDateTime dataInternamento;
    private LocalDateTime dataAlta;

    @ManyToOne
    @JoinColumn(name = "medico_id")
    private MedicoEntity medico;
}
