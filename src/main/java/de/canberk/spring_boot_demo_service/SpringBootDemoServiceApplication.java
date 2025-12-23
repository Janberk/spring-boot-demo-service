package de.canberk.spring_boot_demo_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class SpringBootDemoServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootDemoServiceApplication.class, args);
    }

}
