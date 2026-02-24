package ru.netology.bff.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import ru.netology.bff.client.OrdersServiceClient;
import ru.netology.bff.client.UsersServiceClient;
import ru.netology.bff.model.UserProfileResponse;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping(value = "/api/site-bff", produces = MediaType.APPLICATION_JSON_VALUE)
public class SiteBffController {

    private final UsersServiceClient usersServiceClient;
    private final OrdersServiceClient ordersServiceClient;

    public SiteBffController(UsersServiceClient usersServiceClient,
                             OrdersServiceClient ordersServiceClient) {
        this.usersServiceClient = usersServiceClient;
        this.ordersServiceClient = ordersServiceClient;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<UserProfileResponse> getUserProfile(@PathVariable Long userId) {
        UserProfileResponse.UserInfo user = usersServiceClient.getUser(userId);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        List<UserProfileResponse.OrderInfo> orders = ordersServiceClient.getOrdersByUserId(userId);
        if (orders == null) {
            orders = Collections.emptyList();
        }
        UserProfileResponse response = new UserProfileResponse(user, orders);
        return ResponseEntity.ok(response);
    }

    @ExceptionHandler(HttpClientErrorException.NotFound.class)
    public ResponseEntity<Void> handleNotFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
