package com.VitalFlow.eurekaserviceYoga.repository;

import com.VitalFlow.eurekaserviceYoga.model.YogaParticipant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface YogaParticipantRepository extends JpaRepository<YogaParticipant, Long> {
}
