package com.api.searchResolver.integration;

import com.api.searchResolver.SearchResolverApplication;
import com.api.searchResolver.infrastructure.in.web.controller.DTO.response.SearchResponseDTO;
import com.api.searchResolver.infrastructure.out.persistence.entity.SearchEntity;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.http.*;

import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.redpanda.RedpandaContainer;
import org.testcontainers.shaded.org.awaitility.Awaitility;
import org.testcontainers.utility.DockerImageName;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@SpringBootTest(
        classes = SearchResolverApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class SearchResolverIntegrationTest {

    static MongoDBContainer mongo =
            new MongoDBContainer(DockerImageName.parse("mongo:6"));

    static RedpandaContainer redpanda =
            new RedpandaContainer(DockerImageName.parse("docker.redpanda.com/redpandadata/redpanda:latest"));

    static {
        mongo.start();
        redpanda.start();
    }

    @DynamicPropertySource
    static void config(DynamicPropertyRegistry registry) {
        registry.add("spring.data.mongodb.uri", mongo::getReplicaSetUrl);
        registry.add("spring.kafka.bootstrap-servers", redpanda::getBootstrapServers);
        registry.add("spring.kafka.consumer.auto-offset-reset", () -> "earliest");
        registry.add("spring.kafka.consumer.enable-auto-commit", () -> "true");
    }

    @Autowired
    private TestRestTemplate rest;

    @Autowired
    private MongoTemplate mongoTemplate;

    @LocalServerPort
    int port;

    String baseUrl;

    @BeforeEach
    void setup() {
        baseUrl = "http://localhost:" + port + "/search";

        mongoTemplate.dropCollection(SearchEntity.class);
    }

    private HttpHeaders jsonHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }


    @Test
    @DisplayName("E2E flow")
    void testEndToEndFlow() {

        String body = """
        {
          "hotelId": "HOTEL123",
          "checkIn": "29/12/2023",
          "checkOut": "31/12/2023",
          "ages": [30,29]
        }
        """;

        HttpEntity<String> entity = new HttpEntity<>(body, jsonHeaders());
        ResponseEntity<SearchResponseDTO> postResponse =
                rest.postForEntity(baseUrl, entity, SearchResponseDTO.class);


        assertEquals(200, postResponse.getStatusCode().value());
        String searchId = postResponse.getBody().searchId();
        assertNotNull(searchId);

        Awaitility.await()
                .atMost(Duration.ofSeconds(12))
                .pollInterval(Duration.ofMillis(300))
                .until(() ->
                        mongoTemplate.exists(
                                Query.query(Criteria.where("_id").is(searchId)),
                                SearchEntity.class
                        ));

        ResponseEntity<String> getResponse =
                rest.getForEntity(baseUrl + "/count?searchId=" + searchId, String.class);

        assertEquals(200, getResponse.getStatusCode().value());
        assertTrue(getResponse.getBody().contains("\"count\":1"));
    }

    @Test
    @DisplayName("GET /count 400 Invalid argument")
    void testGetCountNotFound() {

        String invalidId = "non-existing-id";

        ResponseEntity<String> response =
                rest.getForEntity(baseUrl + "/count?searchId=" + invalidId, String.class);

        assertEquals(400, response.getStatusCode().value());
        assertTrue(response.getBody().contains("Search not found"));
    }


    @Test
    @DisplayName("POST /search 400 Validation Error")
    void testCreateSearchInvalidData() {

        String body = """
        {
          "hotelId": "",
          "checkIn": "",
          "checkOut": "",
          "ages": []
        }
        """;

        HttpEntity<String> entity = new HttpEntity<>(body, jsonHeaders());

        ResponseEntity<String> response =
                rest.postForEntity(baseUrl, entity, String.class);

        assertEquals(400, response.getStatusCode().value());
        assertTrue(response.getBody().contains("Validation Error"));
        assertTrue(response.getBody().contains("hotelId"));
        assertTrue(response.getBody().contains("checkIn"));
        assertTrue(response.getBody().contains("checkOut"));
        assertTrue(response.getBody().contains("ages"));
    }
}
