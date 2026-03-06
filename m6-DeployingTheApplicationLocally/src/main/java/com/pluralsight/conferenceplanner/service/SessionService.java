package com.pluralsight.conferenceplanner.service;

import com.pluralsight.conferenceplanner.api.SessionCreateRequest;
import com.pluralsight.conferenceplanner.api.SessionResponse;
import com.pluralsight.conferenceplanner.api.SessionUpdateRequest;
import com.pluralsight.conferenceplanner.data.SessionEntity;
import com.pluralsight.conferenceplanner.data.SessionRepository;
import com.pluralsight.conferenceplanner.error.BadRequestException;
import com.pluralsight.conferenceplanner.error.NotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SessionService {
    private final SessionRepository sessionRepository;

    public SessionService(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    public List<SessionResponse> getAll(Optional<String> track, Optional<String> speaker) {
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

        return sessions.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public SessionResponse getById(Long id) {
        return sessionRepository
                .findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new NotFoundException("Session not found"));
    }

    public SessionResponse addSession(SessionCreateRequest request) {
        validateTimes(request.startTime(), request.endTime());
        SessionEntity entity = new SessionEntity();
        mapToEntity(request, entity);
        SessionEntity saved = sessionRepository.save(entity);
        return mapToResponse(saved);
    }

    public SessionResponse updateSession(Long id, SessionUpdateRequest request) {
        validateTimes(request.startTime(), request.endTime());
        SessionEntity entity = sessionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Session not found with id: " + id));
        mapToEntity(request, entity);
        SessionEntity saved = sessionRepository.save(entity);
        return mapToResponse(saved);
    }

    public void deleteSession(Long id) {
        if (!sessionRepository.existsById(id)) {
            throw new NotFoundException("Session not found with id: " + id);
        }
        sessionRepository.deleteById(id);
    }

    private void mapToEntity(SessionCreateRequest request, SessionEntity entity) {
        entity.setTitle(request.title());
        entity.setSpeaker(request.speaker());
        entity.setStartTime(request.startTime());
        entity.setEndTime(request.endTime());
        entity.setRoom(request.room());
        entity.setTrack(request.track());
    }

    private void mapToEntity(SessionUpdateRequest request, SessionEntity entity) {
        entity.setTitle(request.title());
        entity.setSpeaker(request.speaker());
        entity.setStartTime(request.startTime());
        entity.setEndTime(request.endTime());
        entity.setRoom(request.room());
        entity.setTrack(request.track());
    }

    private SessionResponse mapToResponse(SessionEntity entity) {
        return new SessionResponse(
                entity.getId(),
                entity.getTitle(),
                entity.getSpeaker(),
                entity.getStartTime(),
                entity.getEndTime(),
                entity.getRoom(),
                entity.getTrack()
        );
    }

    private void validateTimes(LocalDateTime start, LocalDateTime end) {
        if (end.isBefore(start)) {
            throw new BadRequestException("End time must be after start time");
        }
    }
}
