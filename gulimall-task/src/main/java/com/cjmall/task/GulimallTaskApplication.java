package com.cjmall.task;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class GulimallTaskApplication {

    public static void main(String[] args) {
        SpringApplication.run(GulimallTaskApplication.class, args);
    }

}
