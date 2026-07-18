/*
This file contains a test, which can be described as a full-stack integration test.
*/

package com.github.tutorial_about_java_40;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

/*
[Due to these annotations,]
The embedded server starts on a random port ...,
and the actual port is configured automatically in the base URL for the `RestTestClient`.
*/
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class HelloControllerIntegrationTest {
    
    @Autowired
    private RestTestClient client;

    @Test
    public void getHello() {
        client
            .get().uri("/")
            .exchangeSuccessfully()
            .expectBody(String.class)
            .isEqualTo("Greetings from Spring Boot!")
        ;
    }

}
