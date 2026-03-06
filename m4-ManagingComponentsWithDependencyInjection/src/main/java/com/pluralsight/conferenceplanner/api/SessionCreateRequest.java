package com.pluralsight.conferenceplanner.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record SessionCreateRequest(
        @NotBlank @Size(min = 3, max = 120) String title,
        @NotBlank @Size(min = 2, max = 80) String speaker,
        @NotNull LocalDateTime startTime,
        @NotNull LocalDateTime endTime,
        @NotBlank String room,
        @Size(max = 40) String track
) {}
