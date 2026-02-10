package com.hrplatform.backend.config;

import com.mongodb.client.MongoClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class MongoConfig {

    // ✅ DEFAULT mongoTemplate (REQUIRED by repositories)
    @Primary
    @Bean(name = "mongoTemplate")
    public MongoTemplate defaultMongoTemplate() {
        return new MongoTemplate(
                MongoClients.create("mongodb://localhost:27017"),
                "admin"   // choose ONE main DB for repositories (jobs, applications, etc.)
        );
    }

    // 🔐 ADMIN AUTH DB
    @Bean(name = "adminMongoTemplate")
    public MongoTemplate adminMongoTemplate() {
        return new MongoTemplate(
                MongoClients.create("mongodb://localhost:27017"),
                "admin"
        );
    }

    // 👤 USER AUTH DB
    @Bean(name = "userMongoTemplate")
    public MongoTemplate userMongoTemplate() {
        return new MongoTemplate(
                MongoClients.create("mongodb://localhost:27017"),
                "test"
        );
    }
}
