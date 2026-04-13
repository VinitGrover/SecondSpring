package com.example.repository;

import com.example.db.DatabaseConnection;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {
    private DatabaseConnection db;

    public UserRepository(DatabaseConnection db) {
        this.db = db;
    }

    public void save(String name) {
        db.addUsers(name);
    }

    public List<String> findAll(){
        return db.getUsers();
    }

}
