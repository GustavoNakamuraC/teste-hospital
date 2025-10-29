package com.hospital.ControleHospital.infrastructure.repository;

import com.hospital.ControleHospital.domain.Status;
import com.hospital.ControleHospital.infrastructure.entity.QuartoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuartoRepository extends JpaRepository<QuartoEntity,Long> {

    List<QuartoEntity> findAllByAlaEspecialidade(String alaEspecialidade);

    List<QuartoEntity> findAllByStatus(Status status);
}
