package com.jeeva.springcoredemo.config;
import com.jeeva.springcoredemo.common.Coach;
import com.jeeva.springcoredemo.common.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {

    @Bean("aquatic")
    public Coach swimCoach(){
        return new SwimCoach();
    }

}
