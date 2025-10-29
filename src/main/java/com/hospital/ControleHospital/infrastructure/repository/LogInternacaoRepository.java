package com.hospital.ControleHospital.infrastructure.repository;

import com.hospital.ControleHospital.domain.LogInternacao;
import com.hospital.ControleHospital.infrastructure.entity.LogInternacaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LogInternacaoRepository extends JpaRepository<LogInternacaoEntity, Long> {

    Optional<LogInternacaoEntity> findByPacienteIdAndDataAltaIsNull(Long idPaciente);

    List<LogInternacaoEntity> findAllByPacienteId(Long idPaciente);

    List<LogInternacaoEntity> findAllByLeitoId(Long idLeito);
}
