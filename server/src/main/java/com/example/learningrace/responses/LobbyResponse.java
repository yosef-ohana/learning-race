package com.example.learningrace.responses;

import java.util.List;

public class LobbyResponse extends BasicResponse {

    private Long raceId;
    private String raceCode;
    private String raceStatus;
    private List<String> participants;
    private Integer participantsCount;
    private Integer maxParticipants;
    private Boolean canStart;

    public LobbyResponse() {
    }

    public LobbyResponse(boolean success, String message, Long raceId, String raceCode, String raceStatus,
                         List<String> participants, Integer participantsCount, Integer maxParticipants, Boolean canStart) {
        super(success, message);
        this.raceId = raceId;
        this.raceCode = raceCode;
        this.raceStatus = raceStatus;
        this.participants = participants;
        this.participantsCount = participantsCount;
        this.maxParticipants = maxParticipants;
        this.canStart = canStart;
    }

    public Long getRaceId() {
        return raceId;
    }

    public void setRaceId(Long raceId) {
        this.raceId = raceId;
    }

    public String getRaceCode() {
        return raceCode;
    }

    public void setRaceCode(String raceCode) {
        this.raceCode = raceCode;
    }

    public String getRaceStatus() {
        return raceStatus;
    }

    public void setRaceStatus(String raceStatus) {
        this.raceStatus = raceStatus;
    }

    public List<String> getParticipants() {
        return participants;
    }

    public void setParticipants(List<String> participants) {
        this.participants = participants;
    }

    public Integer getParticipantsCount() {
        return participantsCount;
    }

    public void setParticipantsCount(Integer participantsCount) {
        this.participantsCount = participantsCount;
    }

    public Integer getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(Integer maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public Boolean getCanStart() {
        return canStart;
    }

    public void setCanStart(Boolean canStart) {
        this.canStart = canStart;
    }
}