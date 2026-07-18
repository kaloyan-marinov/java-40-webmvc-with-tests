package com.github.tutorial_about_java_40;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/*
[This annotation means that
the annotated class] is ready for use by Spring MVC to handle web requests.

When invoked from a browser or by using `curl` on the command line,
the method returns pure text.
That is because `@RestController` combines `@Controller` and `@ResponseBody`,
two annotations that results in web requests returning data rather than a view.
*/
@RestController
public class HelloController {
    
    @GetMapping("/")
    public String index() {
        return "Greetings from Spring Boot!";
    }

}
