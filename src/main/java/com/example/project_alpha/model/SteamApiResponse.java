thpackage com.example.project_alpha.model;

import java.util.List;
import java.util.Map;

public class SteamApiResponse {
    private String response;
    private Map<String, Object> games;
    private List<Map<String, Object>> gameDetails;
    
    // Getters and Setters
    public String getResponse() {
        return response;
    }
    
    public void setResponse(String response) {
        this.response = response;
    }
    
    public Map<String, Object> getGames() {
        return games;
    }
    
    public void setGames(Map<String, Object> games) {
        this.games = games;
    }
    
    public List<Map<String, Object>> getGameDetails() {
        return gameDetails;
    }
    
    public void setGameDetails(List<Map<String, Object>> gameDetails) {
        this.gameDetails = gameDetails;
    }
}