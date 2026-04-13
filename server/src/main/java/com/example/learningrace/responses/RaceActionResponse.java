package com.example.learningrace.responses;

public class RaceActionResponse extends BasicResponse {

    private Long raceId;
    private String raceCode;
    private String status;

    public RaceActionResponse() {
    }

    public RaceActionResponse(boolean success, String message, Long raceId, String raceCode, String status) {
        super(success, message);
        this.raceId = raceId;
        this.raceCode = raceCode;
        this.status = status;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}