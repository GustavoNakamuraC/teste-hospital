package com.hospital.ControleHospital.infrastructure.repository;

import com.hospital.ControleHospital.infrastructure.entity.ExameEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface ExameRepository extends JpaRepository<ExameEntity,Integer> {
    Optional<ExameEntity> findByPacienteIdAndDataHora(Long idPaciente, LocalDateTime dataHora);
}
