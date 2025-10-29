package com.hospital.ControleHospital.infrastructure.repository;

import com.hospital.ControleHospital.domain.Status;
import com.hospital.ControleHospital.infrastructure.entity.LeitoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LeitoRepository extends JpaRepository<LeitoEntity,Long> {

    List<LeitoEntity> findAllByStatusAndQuartoAlaEspecialidade(Status status, String alaEspecialidade);

    Optional<LeitoEntity> findByPacienteId(Long idPaciente);

    List<LeitoEntity> findAllByQuartoId(Long idQuarto);
}
