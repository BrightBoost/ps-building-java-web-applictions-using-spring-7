package com.pluralsight.conferenceplanner.data;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SessionRepository extends JpaRepository<SessionEntity, Long> {
    List<SessionEntity> findByTrackIgnoreCase(String track);
    List<SessionEntity> findBySpeakerContainingIgnoreCase(String speaker);
}
