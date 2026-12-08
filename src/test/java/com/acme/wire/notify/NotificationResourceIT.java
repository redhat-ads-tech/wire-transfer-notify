package com.acme.wire.notify;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
class NotificationResourceIT {

    @Test
    void sendAndListNotification() {
        given()
            .contentType("application/json")
            .body("""
                {
                  "channel": "EMAIL",
                  "recipient": "ops@acme.com",
                  "subject": "Wire WT-2001 cleared",
                  "body": "Transfer completed successfully."
                }
                """)
        .when()
            .post("/api/notifications")
        .then()
            .statusCode(201)
            .body("status", equalTo("SENT"))
            .body("id", notNullValue());

        given()
        .when()
            .get("/api/notifications")
        .then()
            .statusCode(200)
            .body("size()", greaterThanOrEqualTo(1));
    }

    @Test
    void statsEndpointReturnsJson() {
        given()
        .when()
            .get("/api/notifications/stats")
        .then()
            .statusCode(200)
            .body(containsString("total"));
    }

    @Test
    void notFoundForMissingId() {
        given()
        .when()
            .get("/api/notifications/nonexistent")
        .then()
            .statusCode(404);
    }
}
