package com.example.learningrace.responses;

public class StudentRaceStateResponse extends BasicResponse {

    private String raceStatus;
    private Boolean canPlay;
    private Long participantId;
    private String displayName;
    private Integer position;
    private Integer points;

    public StudentRaceStateResponse() {
    }

    public StudentRaceStateResponse(boolean success, String message, String raceStatus, Boolean canPlay,
                                    Long participantId, String displayName, Integer position, Integer points) {
        super(success, message);
        this.raceStatus = raceStatus;
        this.canPlay = canPlay;
        this.participantId = participantId;
        this.displayName = displayName;
        this.position = position;
        this.points = points;
    }

    public String getRaceStatus() {
        return raceStatus;
    }

    public void setRaceStatus(String raceStatus) {
        this.raceStatus = raceStatus;
    }

    public Boolean getCanPlay() {
        return canPlay;
    }

    public void setCanPlay(Boolean canPlay) {
        this.canPlay = canPlay;
    }

    public Long getParticipantId() {
        return participantId;
    }

    public void setParticipantId(Long participantId) {
        this.participantId = participantId;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }

    public Integer getPoints() {
        return points;
    }

    public void setPoints(Integer points) {
        this.points = points;
    }
}