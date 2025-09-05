package com.excelr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.excelr.entity.CitizenPlan;

public interface CitizenPlanRepository extends JpaRepository<CitizenPlan, Integer> {
}
