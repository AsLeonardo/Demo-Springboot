package com.example.project_alpha.controller;

import com.example.project_alpha.model.GameDetails;
import com.example.project_alpha.model.SteamApiResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SteamControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${steam.api.key}")
    private String steamApiKey;

    @Test
    void testGetTestEndpoint() {
        String url = "http://localhost:" + port + "/api/steam/test";
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        
        assertEquals(200, response.getStatusCode().value());
        assertEquals("Steam API Controller is working!", response.getBody());
    }

    @Test
    void testGetOwnedGamesEndpoint() {
        String url = "http://localhost:" + port + "/api/steam/owned-games?steamId=76561198000000000";
        
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        
        // Should return 200 or 404 (not 500)
        assertEquals(200, response.getStatusCode().value());
        // If Steam ID doesn't exist, we expect 404
        if (response.getStatusCode().value() == 404) {
            assertTrue(response.getBody().contains("No games found"));
        } else {
            // If it succeeds, check the response
            assertNotNull(response.getBody());
            assertTrue(response.getBody().contains("\"games\""));
        }
    }

    @Test
    void testInvalidSteamId() {
        String url = "http://localhost:" + port + "/api/steam/owned-games?steamId=invalid";
        
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        
        // Should return 404
        assertEquals(404, response.getStatusCode().value());
    }

    @Test
    void testMissingSteamId() {
        String url = "http://localhost:" + port + "/api/steam/owned-games";
        
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        
        // Should return 400 Bad Request
        assertEquals(400, response.getStatusCode().value());
    }

    @Test
    void testParseGames() {
        // Simulate API response data
        Map<String, Object> gamesMap = new HashMap<>();
        
        Map<String, Object> game1 = new HashMap<>();
        game1.put("appid", 730);
        game1.put("name", "Counter-Strike: Global Offensive");
        game1.put("playtime_forever", 15000);
        game1.put("playtime_last_2_weeks", 120);
        game1.put("playtime_last_3_months", 500);
        game1.put("playtime_last_year", 2000);
        
        gamesMap.put("games", List.of(game1));
        
        List<GameDetails> gameList = parseGames(gamesMap);
        
        assertEquals(1, gameList.size());
        assertEquals("Counter-Strike: Global Offensive", gameList.get(0).getName());
        assertEquals(15000, gameList.get(0).getPlaytimeForever());
        assertEquals(120, gameList.get(0).getPlaytimeLast2Weeks());
    }

    @Test
    void testParseGamesWithMissingFields() {
        // Test with null games map
        List<GameDetails> gameList = parseGames(null);
        assertTrue(gameList.isEmpty());
        
        // Test with empty games map
        Map<String, Object> emptyMap = new HashMap<>();
        List<GameDetails> emptyList = parseGames(emptyMap);
        assertTrue(emptyList.isEmpty());
    }

    private List<GameDetails> parseGames(Map<String, Object> gamesMap) {
        List<GameDetails> gameList = new java.util.ArrayList<>();
        
        if (gamesMap != null && gamesMap.containsKey("games")) {
            @SuppressWarnings("unchecked")
            java.util.List<Map<String, Object>> games = (java.util.List<Map<String, Object>>) gamesMap.get("games");
            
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