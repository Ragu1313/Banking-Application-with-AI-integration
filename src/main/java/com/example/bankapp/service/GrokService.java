package com.example.bankapp.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class GrokService {

    @Value("${grok.api.key}")
    private String apiKey;

    @Value("${grok.api.url}")
    private String apiUrl;

    public String askGrok(String prompt) {

        try {

//            System.out.println("=== AI API CALL STARTED ===");
//            System.out.println("API URL : " + apiUrl);
//            System.out.println("API KEY PRESENT : " + (apiKey != null && !apiKey.isEmpty()));

            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(apiKey);
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, Object> body = new HashMap<>();
            body.put("model", "llama-3.1-8b-instant");

            List<Map<String, String>> messages = new ArrayList<>();

            Map<String, String> msg = new HashMap<>();
            msg.put("role", "user");
            msg.put("content", prompt);

            messages.add(msg);
            body.put("messages", messages);

//            System.out.println("Request Body : " + body);

            HttpEntity<Map<String, Object>> entity =
                    new HttpEntity<>(body, headers);

            ResponseEntity<String> response =
                    restTemplate.postForEntity(
                            apiUrl,
                            entity,
                            String.class
                    );

//            System.out.println("Response Status Code : " + response.getStatusCode());
//            System.out.println("Response Body : " + response.getBody());

            ObjectMapper mapper = new ObjectMapper();

            JsonNode root =
                    mapper.readTree(response.getBody());

            String result = root
                    .path("choices")
                    .get(0)
                    .path("message")
                    .path("content")
                    .asText();

//            System.out.println("Final AI Result : " + result);

            return result;

        } catch (Exception e) {

//            System.out.println("=== ERROR OCCURRED ===");
//            System.out.println("Error Message : " + e.getMessage());
            e.printStackTrace();

            return "Unable to fetch AI suggestion now.";
        }
    }
}