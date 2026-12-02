package edu.cwi;

import io.javalin.Javalin;
import io.javalin.testtools.JavalinTest;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;


import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static io.javalin.apibuilder.ApiBuilder.*;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(OrderAnnotation.class)
class TransactionControllerTests {

    // Create an app without calling .start()
    Javalin app = Javalin.create(config -> {
        config.routes.apiBuilder(() -> {
            path("/users", () -> {
                crud("/{id}", new UsersController());
            });
        });
    });

    @Test
    @Order(1)
    void get_transaction_returns_200() {
        JavalinTest.test(app, (server, client) -> {

            var response = client.get("/users/1");

            assertEquals(response.code(), 200);
        });
    }
}


