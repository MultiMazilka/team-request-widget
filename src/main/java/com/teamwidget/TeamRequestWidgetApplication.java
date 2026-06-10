package com.teamwidget;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class TeamRequestWidgetApplication {

    public static void main(String[] args) {
        SpringApplication.run(TeamRequestWidgetApplication.class, args);
    }
}
