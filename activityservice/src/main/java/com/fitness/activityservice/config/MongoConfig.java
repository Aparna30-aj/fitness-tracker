package com.fitness.activityservice.config;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
@EnableMongoAuditing
public class MongoConfig {
    @Autowired
    MongoTemplate mongoTemplate;
    @PostConstruct
    public void checkDB() {
        System.out.println("Connected DB: " + mongoTemplate.getDb().getName());
    }
}