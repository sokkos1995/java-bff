package ru.netology.bff.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import ru.netology.bff.model.UserProfileResponse.OrderInfo;

import java.util.List;

@Component
public class OrdersServiceClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public OrdersServiceClient(RestTemplate restTemplate,
                               @Value("${services.orders.url:http://localhost:8082}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<OrderInfo> getOrdersByUserId(Long userId) {
        String url = baseUrl + "/api/orders/by-user/" + userId;
        return restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<OrderInfo>>() {}
        ).getBody();
    }
}
