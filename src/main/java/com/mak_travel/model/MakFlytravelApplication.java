package com.mak_flytravel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.mak_flytravel.model")
public class MakFlytravelApplication {

    public static void main(String[] args) {
        SpringApplication.run(MakFlytravelApplication.class, args);
    }

}
