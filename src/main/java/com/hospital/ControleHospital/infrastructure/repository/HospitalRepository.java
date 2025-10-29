package com.hospital.ControleHospital.infrastructure.repository;

import com.hospital.ControleHospital.infrastructure.entity.HospitalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HospitalRepository extends JpaRepository<HospitalEntity, Long> {
}
