package com.logan.diabetics.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.logan.diabetics.repository.ReadingRepository;
import com.logan.diabetics.repository.UserRepository;
import com.logan.diabetics.model.AppUser;
import com.logan.diabetics.model.Reading;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    ReadingRepository readingRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${spring.ai.openai.apikey}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    private final String AI_API_URL = "https://api.openai.com/v1/chat/completions";

    public ResponseEntity<Boolean> addUser(AppUser newUser) {
        try{
            String encodedPassword = passwordEncoder.encode(newUser.getPassword());
            newUser.setPassword(encodedPassword);
            userRepository.save(newUser);
            return new ResponseEntity<>(true, HttpStatus.OK);
        }
        catch(Exception e){
            System.out.println(newUser.getUsername());
            System.out.println(newUser.getPassword());
            return new ResponseEntity<>(false, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<Boolean> login(AppUser curUser) {
        try{
            Optional<AppUser> userOptional = userRepository.findByUsername(curUser.getUsername());
            if(userOptional.isPresent()){
                AppUser dbUser = userOptional.get();
                return new ResponseEntity<>(dbUser.getPassword().equals(curUser.getPassword()), HttpStatus.OK);
            }
            return new ResponseEntity<>(false, HttpStatus.BAD_REQUEST);
        }
        catch(Exception e){
            return new ResponseEntity<>(false, HttpStatus.BAD_REQUEST);
        }
    }

    public String generateSummary(AppUser user) {
        List<Reading> readings = getReadingsForUser(user);

        if(readings.isEmpty()){
            return "No readings available for the user.";
        }

        StringBuilder prompt = new StringBuilder("Summarize the diabetes trends for the following readings (BF = Before Food, AF = After Food):\n");
        for (Reading reading : readings) {
            prompt.append("Date: ").append(reading.getDate()).append(", Value: ")
                    .append(reading.getValue()).append(", Type: ")
                    .append(reading.getFastingDetail()).append(" (" + ("BF".equals(reading.getFastingDetail()) ? "Before Food" : "After Food") + ")\n");
        }

        return callAIService(prompt.toString());
    }

    private List<Reading> getReadingsForUser(AppUser user) {
        return readingRepository.findByAppUser(user);
    }

    private String callAIService(String prompt){
        try{
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + apiKey);
            headers.set("Content-Type", "application/json");

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "gpt-3.5-turbo");
            requestBody.put("messages", List.of(Map.of("role", "user", "content", prompt)));
            requestBody.put("max_tokens", 150);

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
            ResponseEntity<String> response = restTemplate.exchange(AI_API_URL, HttpMethod.POST, request, String.class);

            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode responseJson = objectMapper.readTree(response.getBody());
            return responseJson.path("choices").get(0).path("message").path("content").asText();

        } catch (Exception e) {
            return "Error calling AI service: " + e.getMessage();
        }
    }
}
