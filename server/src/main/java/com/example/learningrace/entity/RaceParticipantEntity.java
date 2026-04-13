package com.example.learningrace.entity;

import java.time.LocalDateTime;

public class RaceParticipantEntity {

    private Long id;
    private Long raceId;
    private Long userId;
    private Integer joinOrder;
    private Integer position;
    private Integer points;
    private Integer decisionMeter;
    private Double speedMultiplier;
    private LocalDateTime freezeUntil;
    private Boolean isBehindEligible;
    private Boolean finished;
    private Integer finishRank;
    private LocalDateTime lastActionAt;

    public RaceParticipantEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRaceId() {
        return raceId;
    }

    public void setRaceId(Long raceId) {
        this.raceId = raceId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getJoinOrder() {
        return joinOrder;
    }

    public void setJoinOrder(Integer joinOrder) {
        this.joinOrder = joinOrder;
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

    public Integer getDecisionMeter() {
        return decisionMeter;
    }

    public void setDecisionMeter(Integer decisionMeter) {
        this.decisionMeter = decisionMeter;
    }

    public Double getSpeedMultiplier() {
        return speedMultiplier;
    }

    public void setSpeedMultiplier(Double speedMultiplier) {
        this.speedMultiplier = speedMultiplier;
    }

    public LocalDateTime getFreezeUntil() {
        return freezeUntil;
    }

    public void setFreezeUntil(LocalDateTime freezeUntil) {
        this.freezeUntil = freezeUntil;
    }

    public Boolean getIsBehindEligible() {
        return isBehindEligible;
    }

    public void setIsBehindEligible(Boolean isBehindEligible) {
        this.isBehindEligible = isBehindEligible;
    }

    public Boolean getFinished() {
        return finished;
    }

    public void setFinished(Boolean finished) {
        this.finished = finished;
    }

    public Integer getFinishRank() {
        return finishRank;
    }

    public void setFinishRank(Integer finishRank) {
        this.finishRank = finishRank;
    }

    public LocalDateTime getLastActionAt() {
        return lastActionAt;
    }

    public void setLastActionAt(LocalDateTime lastActionAt) {
        this.lastActionAt = lastActionAt;
    }
}