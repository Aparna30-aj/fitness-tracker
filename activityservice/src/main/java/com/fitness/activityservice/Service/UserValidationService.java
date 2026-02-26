package com.fitness.activityservice.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.hc.client5.http.ssl.HttpsSupport;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserValidationService {

    private final WebClient userServiceWebClient;

    public boolean validateUser(String userId){
        log.info("calling user validation for user id : "+userId);

        try {
            return userServiceWebClient.get()
                    .uri("/api/users/{userId}/validate",userId)
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();
        }
        catch (WebClientResponseException we){
            if(we.getStatusCode()== HttpStatus.NOT_FOUND)
                throw new RuntimeException("user not found: "+userId);
            else if (we.getStatusCode()==HttpStatus.BAD_REQUEST) {
                throw new RuntimeException("invalid Request: "+userId);
                
            }
        }
        return false;
    }

}
