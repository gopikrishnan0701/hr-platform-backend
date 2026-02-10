package com.hrplatform.backend.repository;

import com.hrplatform.backend.model.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

@Repository
public class AdminRepository {

    @Autowired
    @Qualifier("adminMongoTemplate")
    private MongoTemplate mongoTemplate;

    public Admin findByEmail(String email) {
        return mongoTemplate.findOne(
                Query.query(Criteria.where("email").is(email)),
                Admin.class,
                "admins"
        );
    }
}
