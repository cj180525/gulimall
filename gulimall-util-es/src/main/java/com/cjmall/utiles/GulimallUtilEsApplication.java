package com.cjmall.utiles;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.cjmall.utiles.feign")
public class GulimallUtilEsApplication {

	public static void main(String[] args) {
		SpringApplication.run(GulimallUtilEsApplication.class, args);
	}

}
