package com.pluralsight.conferenceplanner.api;

import java.time.LocalDateTime;

public record SessionResponse(
        Long id,
        String title,
        String speaker,
        LocalDateTime startTime,
        LocalDateTime endTime,
        String room,
        String track
) {}
