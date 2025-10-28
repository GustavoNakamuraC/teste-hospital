package com.hospital.ControleHospital.infrastructure.repository;

import com.hospital.ControleHospital.infrastructure.entity.LeitoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeitoRepository extends JpaRepository<LeitoEntity,Long> {
}
