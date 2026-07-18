/*
This file contains a test, which mocks the HTTP request cycle.
*/

package com.github.tutorial_about_java_40;

import static org.hamcrest.Matchers.equalTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/*
[These annotations serve]
to inject a `MockMvc` instance.



Having used `@SpringBootTest`,
we are asking for the whole «application context» to be created.

An alternative would be to ask Spring Boot to create only the web layers of the context
by using `@WebMvcTest`.

In either case,
Spring Boot automatically tries to locate the main application class of your application,
but you can override it or narrow it down if you want to build something different.
*/
@SpringBootTest
@AutoConfigureMockMvc
public class HelloControllerTest {
    
    /*
    `MockMvc` comes from Spring Test
    and lets you, through a set of convenient builder classes,
        send HTTP requests into the `DispatcherServlet`
        and
        make assertions about the result.
    */
    @Autowired
    private MockMvc mvc;

    @Test
    public void getHello() throws Exception {
        mvc
            .perform(
                get("/").accept(MediaType.APPLICATION_JSON)
            )
            .andExpect(
                status().isOk()
            )
            .andExpect(
                content().string(
                    equalTo("Greetings from Spring Boot!")
                )
            );
    }
}
