package com.pluralsight.conferenceplanner.config;

import com.pluralsight.conferenceplanner.data.SessionEntity;
import com.pluralsight.conferenceplanner.data.SessionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner initData(SessionRepository repository, AppProperties appProperties) {
        return args -> {
            if (appProperties.isSeeding() && repository.count() == 0) {
                System.out.println("Seeding initial data...");
                
                SessionEntity session1 = new SessionEntity();
                session1.setTitle("Spring Boot 4 for Beginners");
                session1.setSpeaker("Maaike");
                session1.setStartTime(LocalDateTime.now().plusHours(1));
                session1.setEndTime(LocalDateTime.now().plusHours(2));
                session1.setRoom("Room A");
                session1.setTrack("Spring");
                repository.save(session1);

                SessionEntity session2 = new SessionEntity();
                session2.setTitle("Modern Java Features (Java 25)");
                session2.setSpeaker("Zia");
                session2.setStartTime(LocalDateTime.now().plusHours(3));
                session2.setEndTime(LocalDateTime.now().plusHours(4));
                session2.setRoom("Room B");
                session2.setTrack("Java");
                repository.save(session2);

                SessionEntity session3 = new SessionEntity();
                session3.setTitle("Microservices with Spring Cloud");
                session3.setSpeaker("Prince");
                session3.setStartTime(LocalDateTime.now().plusHours(5));
                session3.setEndTime(LocalDateTime.now().plusHours(6));
                session3.setRoom("Room C");
                session3.setTrack("Cloud");
                repository.save(session3);
                
                System.out.println("Seeding complete.");
            }
        };
    }
}
