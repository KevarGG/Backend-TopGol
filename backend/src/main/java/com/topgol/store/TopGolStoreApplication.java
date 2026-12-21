package com.topgol.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class TopGolStoreApplication {
    public static void main(String[] args) {
        SpringApplication.run(TopGolStoreApplication.class, args);
    }
}