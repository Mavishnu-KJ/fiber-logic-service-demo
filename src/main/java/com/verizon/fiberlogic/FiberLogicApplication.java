package com.verizon.fiberlogic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class FiberLogicApplication {
    public static void main(String[] args) {
        SpringApplication.run(FiberLogicApplication.class, args);
    }
}
