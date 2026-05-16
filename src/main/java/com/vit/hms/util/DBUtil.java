package com.vit.hms.util;

import com.mongodb.MongoClient;
import com.mongodb.MongoClientURI;
import com.mongodb.client.MongoDatabase;

public class DBUtil {
    private static MongoClient mongoClient = null;

    public static MongoDatabase getDBConnection() {
        if (mongoClient == null) {
            // Connect using URI (adjust as needed)
            MongoClientURI uri = new MongoClientURI("mongodb+srv://sharuk:sharuk@sharuk.fhbgo.mongodb.net/");
            mongoClient = new MongoClient(uri);
        }
        MongoDatabase database = mongoClient.getDatabase("house_management_db");
        System.out.println("Connected to the database successfully");
        return database;
    }
}
