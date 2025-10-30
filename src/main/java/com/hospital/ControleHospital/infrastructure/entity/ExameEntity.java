package com.hospital.ControleHospital.infrastructure.entity;

import com.hospital.ControleHospital.domain.StatusExame;
import com.hospital.ControleHospital.domain.TipoExame;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity(name = "Exame")
@Table(name = "exames")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ExameEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_hora")
    private LocalDateTime dataHora;

    @Column(name = "nome_exame")
    private String nomeExame;

    @Column(name = "tipo_exame")
    @Enumerated(EnumType.STRING)
    private TipoExame tipoExame;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id")
    private PacienteEntity paciente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medico_id")
    private MedicoEntity medicoSolicitante;

    @Enumerated(EnumType.STRING)
    private StatusExame status;
}
