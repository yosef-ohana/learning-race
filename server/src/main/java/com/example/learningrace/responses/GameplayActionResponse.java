package com.example.learningrace.responses;

public class GameplayActionResponse extends BasicResponse {

    private Boolean isCorrect;
    private Integer pointsDelta;
    private Integer progressDelta;
    private Integer newPosition;
    private Integer newPoints;
    private Boolean raceFinished;

    public GameplayActionResponse() {
    }

    public GameplayActionResponse(boolean success, String message, Boolean isCorrect, Integer pointsDelta,
                                  Integer progressDelta, Integer newPosition, Integer newPoints,
                                  Boolean raceFinished) {
        super(success, message);
        this.isCorrect = isCorrect;
        this.pointsDelta = pointsDelta;
        this.progressDelta = progressDelta;
        this.newPosition = newPosition;
        this.newPoints = newPoints;
        this.raceFinished = raceFinished;
    }

    public Boolean getIsCorrect() {
        return isCorrect;
    }

    public void setIsCorrect(Boolean isCorrect) {
        this.isCorrect = isCorrect;
    }

    public Integer getPointsDelta() {
        return pointsDelta;
    }

    public void setPointsDelta(Integer pointsDelta) {
        this.pointsDelta = pointsDelta;
    }

    public Integer getProgressDelta() {
        return progressDelta;
    }

    public void setProgressDelta(Integer progressDelta) {
        this.progressDelta = progressDelta;
    }

    public Integer getNewPosition() {
        return newPosition;
    }

    public void setNewPosition(Integer newPosition) {
        this.newPosition = newPosition;
    }

    public Integer getNewPoints() {
        return newPoints;
    }

    public void setNewPoints(Integer newPoints) {
        this.newPoints = newPoints;
    }

    public Boolean getRaceFinished() {
        return raceFinished;
    }

    public void setRaceFinished(Boolean raceFinished) {
        this.raceFinished = raceFinished;
    }
}