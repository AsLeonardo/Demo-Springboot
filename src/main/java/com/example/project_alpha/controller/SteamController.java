package com.example.project_alpha.controller;

import com.example.project_alpha.model.GameDetails;
import com.example.project_alpha.model.SteamApiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/steam")
public class SteamController {

    @Value("${steam.api.key}")
    private String steamApiKey;

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/owned-games")
    public ResponseEntity<String> getOwnedGames(@RequestParam String steamId) {
        try {
            String apiUrl = "https://api.steampowered.com/IPlayerService/GetOwnedGames/v1/?key=" + steamApiKey + "&steamid=" + steamId + "&include_appinfo=true&format=json";
            
            String response = restTemplate.getForObject(apiUrl, String.class);
            
            if (response != null && !response.isEmpty()) {
                // Parse the JSON response and return formatted response
                // For now, returning the raw response as a sample
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.status(404).body("No games found for this Steam ID");
            }
            
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
    
    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Steam API Controller is working!");
    }
}