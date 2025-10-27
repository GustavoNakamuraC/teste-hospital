package com.hospital.ControleHospital.infrastructure.repository;

import com.hospital.ControleHospital.infrastructure.entity.AlaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlaRepository extends JpaRepository<AlaEntity,Integer> {
}
