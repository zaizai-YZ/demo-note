package com.smartnote.smartnotebackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.smartnote")
public class SmartnoteBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartnoteBackendApplication.class, args);
    }

}
