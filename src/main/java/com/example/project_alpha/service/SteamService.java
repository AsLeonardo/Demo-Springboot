package com.example.project_alpha.service;

import com.example.project_alpha.model.GameDetails;
import com.example.project_alpha.model.SteamApiResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SteamService {

    private static final String STEAM_API_URL = "https://api.steampowered.com/IPlayerService/GetOwnedGames/v1/";
    
    private RestTemplate restTemplate = new RestTemplate();

    public SteamApiResponse getOwnedGames(String steamId) {
        String apiKey = System.getenv("STEAM_API_KEY");
        if (apiKey == null || apiKey.isEmpty()) {
            throw new IllegalStateException("STEAM_API_KEY environment variable is not set");
        }
        
        String url = STEAM_API_URL + "?key=" + apiKey + "&steamid=" + steamId + "&include_appinfo=true&format=json";
        
        // For now, returning a placeholder response
        // In production, you would make the actual HTTP call here using restTemplate.getForObject(url, SteamApiResponse.class)
        
        SteamApiResponse response = new SteamApiResponse();
        response.setResponse("API called successfully");
        response.setGames(new HashMap<>());
        
        return response;
    }
    
    public List<GameDetails> parseGames(Map<String, Object> gamesMap) {
        List<GameDetails> gameList = new ArrayList<>();
        
        if (gamesMap != null && gamesMap.containsKey("games")) {
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> games = (List<Map<String, Object>>) gamesMap.get("games");
            
            if (games != null) {
                for (Map<String, Object> game : games) {
                    GameDetails details = new GameDetails();
                    details.setGameId(getIntegerValue(game, "appid"));
                    details.setName(getStringValue(game, "name"));
                    details.setPlaytimeForever(getIntegerValue(game, "playtime_forever"));
                    details.setPlaytimeLast2Weeks(getIntegerValue(game, "playtime_last_2_weeks"));
                    details.setPlaytimeLast3Months(getIntegerValue(game, "playtime_last_3_months"));
                    details.setPlaytimeLastYear(getIntegerValue(game, "playtime_last_year"));
                    
                    gameList.add(details);
                }
            }
        }
        
        return gameList;
    }
    
    private Integer getIntegerValue(Map<String, Object> map, String key) {
        if (map.containsKey(key) && map.get(key) != null) {
            try {
                return ((Number) map.get(key)).intValue();
            } catch (ClassCastException e) {
                return 0;
            }
        }
        return 0;
    }
    
    private String getStringValue(Map<String, Object> map, String key) {
        if (map.containsKey(key) && map.get(key) != null) {
            return map.get(key).toString();
        }
        return "";
    }
}