package ru.netology.bff.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import ru.netology.bff.model.UserProfileResponse.UserInfo;

@Component
public class UsersServiceClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public UsersServiceClient(RestTemplate restTemplate,
                              @Value("${services.users.url:http://localhost:8081}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public UserInfo getUser(Long userId) {
        String url = baseUrl + "/api/users/" + userId;
        return restTemplate.getForObject(url, UserInfo.class);
    }
}
