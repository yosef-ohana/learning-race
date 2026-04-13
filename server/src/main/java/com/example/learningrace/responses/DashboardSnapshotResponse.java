package com.example.learningrace.responses;

import java.util.List;

public class DashboardSnapshotResponse extends BasicResponse {

    private String raceStatus;
    private List<String> participantsPositions;
    private List<String> leaderboard;
    private List<String> recentEvents;

    public DashboardSnapshotResponse() {
    }

    public DashboardSnapshotResponse(boolean success, String message, String raceStatus,
                                     List<String> participantsPositions,
                                     List<String> leaderboard,
                                     List<String> recentEvents) {
        super(success, message);
        this.raceStatus = raceStatus;
        this.participantsPositions = participantsPositions;
        this.leaderboard = leaderboard;
        this.recentEvents = recentEvents;
    }

    public String getRaceStatus() {
        return raceStatus;
    }

    public void setRaceStatus(String raceStatus) {
        this.raceStatus = raceStatus;
    }

    public List<String> getParticipantsPositions() {
        return participantsPositions;
    }

    public void setParticipantsPositions(List<String> participantsPositions) {
        this.participantsPositions = participantsPositions;
    }

    public List<String> getLeaderboard() {
        return leaderboard;
    }

    public void setLeaderboard(List<String> leaderboard) {
        this.leaderboard = leaderboard;
    }

    public List<String> getRecentEvents() {
        return recentEvents;
    }

    public void setRecentEvents(List<String> recentEvents) {
        this.recentEvents = recentEvents;
    }
}