package com.example.cdr.msfrontend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
public class MsFrontendApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsFrontendApplication.class, args);
    }

}
