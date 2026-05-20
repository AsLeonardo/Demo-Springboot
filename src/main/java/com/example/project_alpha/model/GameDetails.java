package com.example.project_alpha.model;

import java.util.Map;

public class GameDetails {
    private String name;
    private int gameId;
    private int playtimeForever;
    private int playtimeLast2Weeks;
    private int playtimeLast3Months;
    private int playtimeLastYear;
    private Map<String, Object> playtime_windows;
    private Map<String, Object> playtime_mac;
    private Map<String, Object> playtime_linux;
    private Map<String, Object> achievementPercentage;
    
    // Getters and Setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getGameId() {
        return gameId;
    }
    
    public void setGameId(int gameId) {
        this.gameId = gameId;
    }
    
    public int getPlaytimeForever() {
        return playtimeForever;
    }
    
    public void setPlaytimeForever(int playtimeForever) {
        this.playtimeForever = playtimeForever;
    }
    
    public int getPlaytimeLast2Weeks() {
        return playtimeLast2Weeks;
    }
    
    public void setPlaytimeLast2Weeks(int playtimeLast2Weeks) {
        this.playtimeLast2Weeks = playtimeLast2Weeks;
    }
    
    public int getPlaytimeLast3Months() {
        return playtimeLast3Months;
    }
    
    public void setPlaytimeLast3Months(int playtimeLast3Months) {
        this.playtimeLast3Months = playtimeLast3Months;
    }
    
    public int getPlaytimeLastYear() {
        return playtimeLastYear;
    }
    
    public void setPlaytimeLastYear(int playtimeLastYear) {
        this.playtimeLastYear = playtimeLastYear;
    }
    
    public Map<String, Object> getPlaytime_windows() {
        return playtime_windows;
    }
    
    public void setPlaytime_windows(Map<String, Object> playtime_windows) {
        this.playtime_windows = playtime_windows;
    }
    
    public Map<String, Object> getAchievementPercentage() {
        return achievementPercentage;
    }
    
    public void setAchievementPercentage(Map<String, Object> achievementPercentage) {
        this.achievementPercentage = achievementPercentage;
    }
}