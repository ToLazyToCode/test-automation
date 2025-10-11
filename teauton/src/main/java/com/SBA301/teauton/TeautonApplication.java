package com.SBA301.teauton;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties
public class TeautonApplication {

    public static void main(String[] args) {
        SpringApplication.run(TeautonApplication.class, args);
    }

}
