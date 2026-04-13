package com.example.learningrace.controllers;

import com.example.learningrace.constants.GameConstants;
import com.example.learningrace.entity.RaceEntity;
import com.example.learningrace.entity.UserEntity;
import com.example.learningrace.enums.RaceStatus;
import com.example.learningrace.enums.UserRole;
import com.example.learningrace.persist.Persist;
import com.example.learningrace.responses.RaceActionResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;

@RestController
public class RaceController {

    private static final String ROOM_CODE_CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";

    private final Persist persist;

    public RaceController(Persist persist) {
        this.persist = persist;
    }

    @PostMapping("/create-race")
    public RaceActionResponse createRace(
            @RequestParam String token,
            @RequestParam(required = false) String raceTitle
    ) {
        RaceActionResponse response = new RaceActionResponse();

        UserEntity teacher = persist.findUserByToken(token);

        if (teacher == null) {
            response.setSuccess(false);
            response.setMessage("Invalid token");
            return response;
        }

        if (teacher.getRole() != UserRole.TEACHER) {
            response.setSuccess(false);
            response.setMessage("Only teacher can create race");
            return response;
        }

        RaceEntity race = new RaceEntity();
        race.setRoomCode(generateUniqueRoomCode());
        race.setTeacherUserId(teacher.getId());
        race.setTitle((raceTitle == null || raceTitle.isBlank()) ? "New Race" : raceTitle.trim());
        race.setStatus(RaceStatus.LOBBY);
        race.setMaxParticipants(GameConstants.MAX_PARTICIPANTS);
        race.setTrackLength(GameConstants.TRACK_LENGTH);
        race.setCreatedAt(LocalDateTime.now());

        persist.createRace(race);

        response.setSuccess(true);
        response.setMessage("Race created successfully");
        response.setRaceId(race.getId());
        response.setRaceCode(race.getRoomCode());
        response.setStatus(race.getStatus().name());

        return response;
    }

    private String generateUniqueRoomCode() {
        for (int i = 0; i < 20; i++) {
            String code = randomRoomCode(GameConstants.ROOM_CODE_LENGTH);
            if (persist.findRaceByRoomCode(code) == null) {
                return code;
            }
        }
        throw new IllegalStateException("Failed to generate unique room code");
    }

    private String randomRoomCode(int length) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int index = ThreadLocalRandom.current().nextInt(ROOM_CODE_CHARS.length());
            builder.append(ROOM_CODE_CHARS.charAt(index));
        }
        return builder.toString();
    }
}