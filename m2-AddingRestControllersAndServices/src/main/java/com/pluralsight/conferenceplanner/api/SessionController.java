package com.pluralsight.conferenceplanner.api;

import com.pluralsight.conferenceplanner.data.SessionEntity;
import com.pluralsight.conferenceplanner.data.SessionRepository;
import com.pluralsight.conferenceplanner.service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @GetMapping
    public List<SessionEntity> getSessions(@RequestParam Optional<String> track,
                                           @RequestParam Optional<String> speaker) {
        return sessionService.getAll(track, speaker);
    }

    @GetMapping("{id}")
    public SessionEntity getSessionById(@PathVariable Long id) {
        return sessionService.getById(id);
    }
}
