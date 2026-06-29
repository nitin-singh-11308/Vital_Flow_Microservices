package com.VitalFlow.eurekaserviceYoga.repository;

import com.VitalFlow.eurekaserviceYoga.model.YogaCoach;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface YogaCoachRepository extends JpaRepository<YogaCoach, UUID> {
}
