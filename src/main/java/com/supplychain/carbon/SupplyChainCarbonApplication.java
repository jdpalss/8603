package com.supplychain.carbon;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class SupplyChainCarbonApplication {

    public static void main(String[] args) {
        SpringApplication.run(SupplyChainCarbonApplication.class, args);
    }
}