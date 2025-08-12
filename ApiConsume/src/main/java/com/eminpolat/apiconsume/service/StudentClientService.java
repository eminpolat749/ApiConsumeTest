package com.eminpolat.apiconsume.service;

import com.eminpolat.apiconsume.dto.AuthRequest;
import com.eminpolat.apiconsume.dto.AuthResponse;
import com.eminpolat.apiconsume.dto.Student;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.Arrays;
import java.util.List;

@Service
public class StudentClientService {
    private final RestTemplate restTemplate;
    private String jwtToken;

    public StudentClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void authenticate() {
        String authUrl = "http://localhost:8080/login/auth";

        AuthRequest request = new AuthRequest("emin", "1234");

        ResponseEntity<AuthResponse> response = restTemplate.postForEntity(authUrl, request, AuthResponse.class);

        if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
            this.jwtToken = response.getBody().getToken();
            System.out.println("✅ Token alındı: " + jwtToken);
        } else {
            throw new RuntimeException("❌ Authentication failed");
        }
    }

    public List<Student> getAllStudents() {
        String url = "http://localhost:8080/api/students";

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(jwtToken);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<Student[]> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                Student[].class
        );

        return Arrays.asList(response.getBody());
    }
}