# Introduction

Spring Boot offers a fast way to build applications.
It looks at the Spring Boot modules you’ve added and at the beans you have configured,
makes reasonable assumptions about what you are missing,
and adds those items.

For example:

- Is `spring-boot-starter-webmvc` on the classpath?
  There are several specific beans you almost always need,
  and Spring Boot adds them automatically.
  A Spring MVC application also needs a servlet container,
  so Spring Boot automatically configures embedded Tomcat.

> Spring Boot does not generate code or make edits to your files.
> Instead, when you start your application,
> Spring Boot dynamically
> wires up beans and settings
> and
> applies them to your «application context».

# Compile the tests and run the via the `maven-surefire-plugin`:

```shell
$ mvn test

# Run only one test class.
$ mvn test \
    -Dtest=HelloControllerIntegrationTest
```

# run the application from the command line with ... Maven

```shell
$ ./mvnw spring-boot:run
# ...
Let's inspect the beans provided by Spring Boot:
applicationAvailability
applicationTaskExecutor
applicationTaskExecutorAsyncConfigurer
basicErrorController
beanNameHandlerMapping
beanNameViewResolver
# ...
org.springframework.boot.http.converter.autoconfigure.Jackson2HttpMessageConvertersConfiguration
# ...
org.springframework.boot.jackson.autoconfigure.JacksonAutoConfiguration
# ...
org.springframework.boot.tomcat.autoconfigure.TomcatWebServerConfiguration
# ...
org.springframework.boot.webmvc.autoconfigure.DispatcherServletAutoConfiguration
# ...
org.springframework.boot.webmvc.autoconfigure.WebMvcAutoConfiguration
# ...
```

(Either use a web browser or)
Use another terminal window to issue these HTTP request:
```shell
$ curl localhost:8080
Greetings from Spring Boot!
```

# build a single executable JAR file that contains all the necessary dependencies, classes, and resources and run that

build the JAR file with
```shell
./mvnw clean package
```

run the JAR file, as follows:
```
java \
    -jar target/tutorial-about-java-40-0.0.1-SNAPSHOT.jar
```

Issue the above-mentioned HTTP request (either via a web browser or via `curl`).
