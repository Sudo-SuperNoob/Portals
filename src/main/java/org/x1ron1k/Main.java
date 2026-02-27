package org.x1ron1k;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
        "org.x1ron1k.controller",
        "org.x1ron1k.model",
        "org.x1ron1k.repo",
        "org.x1ron1k"
})
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
}