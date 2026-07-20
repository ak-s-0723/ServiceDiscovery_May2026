package org.example.servicediscovery_may2026;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ServiceDiscoveryMay2026Application {

    public static void main(String[] args) {
        SpringApplication.run(ServiceDiscoveryMay2026Application.class, args);
    }

}
