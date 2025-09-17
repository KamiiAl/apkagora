package com.example.agorausers.data.local;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class UserEntity {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String username;
    public String email;
    public String passwordHash;
    public String salt;
    public String role; // "ADMIN" or "USER"

    public UserEntity(String username, String email, String passwordHash, String salt, String role) {
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.salt = salt;
        this.role = role;
    }
}
