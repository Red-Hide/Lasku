package com.redhide.webtest;

import org.springframework.boot.SpringApplication;

public class TestWebTestApplication {

    public static void main(String[] args) {
        SpringApplication.from(WebTestApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
