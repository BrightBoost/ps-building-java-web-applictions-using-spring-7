package com.pluralsight.conferenceplanner.service;

import com.pluralsight.conferenceplanner.data.SessionEntity;
import com.pluralsight.conferenceplanner.data.SessionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SessionService {
    private final SessionRepository sessionRepository;

    public SessionService(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    public List<SessionEntity> getAll(Optional<String> track, Optional<String> speaker) {
        List<SessionEntity> sessions;

        if (track.isPresent() && speaker.isPresent()) {
            sessions = sessionRepository.findByTrackIgnoreCase(track.get()).stream()
                    .filter(s -> s.getSpeaker().toLowerCase().contains(speaker.get().toLowerCase()))
                    .toList();
        } else if (track.isPresent()) {
            sessions = sessionRepository.findByTrackIgnoreCase(track.get());
        } else if (speaker.isPresent()) {
            sessions = sessionRepository.findBySpeakerContainingIgnoreCase(speaker.get());
        } else {
            sessions = sessionRepository.findAll();
        }

        return sessions;
    }

    public SessionEntity getById(Long id) {
        return sessionRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Session not found"));
    }
}
