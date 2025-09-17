package com.example.agorausers.data.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.agorausers.data.local .AppDatabase;
import com.example.agorausers.data.local.UserDao;
import com.example.agorausers.data.local.UserEntity;
import com.example.agorausers.util.PasswordUtil;

import java.util.List;

public class UserRepository {
    private UserDao userDao;

    public UserRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        userDao = db.userDao();

        // Crear admin por defecto si no existe ningún usuario
        if (userDao.countUsers() == 0) {
            String salt = PasswordUtil.generateSalt();
            String hash = PasswordUtil.hashPassword("admin123", salt);
            UserEntity admin = new UserEntity("admin", "admin@agora.com", hash, salt, "ADMIN");
            userDao.insert(admin);
        }
    }

    public long registerUser(String username, String email, String password, String role) {
        String salt = PasswordUtil.generateSalt();
        String hash = PasswordUtil.hashPassword(password, salt);
        UserEntity user = new UserEntity(username, email, hash, salt, role);
        return userDao.insert(user);
    }

    public UserEntity findByEmail(String email) {
        return userDao.findByEmail(email);
    }

    public UserEntity findByUsername(String username) {
        return userDao.findByUsername(username);
    }

    public LiveData<List<UserEntity>> getAllUsersLive() {
        return userDao.getAllUsersLive();
    }

    public void deleteUser(UserEntity user) {
        userDao.delete(user);
    }

    public void updateUser(UserEntity user) {
        userDao.update(user);
    }
}