package com.example.agorausers.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.agorausers.data.local.UserEntity;
import com.example.agorausers.data.repository.UserRepository;

import java.util.List;

public class UserViewModel extends AndroidViewModel {
    private UserRepository repo;

    public UserViewModel(@NonNull Application application) {
        super(application);
        repo = new UserRepository(application.getApplicationContext());
    }

    public long registerUser(String username, String email, String password, String role) {
        return repo.registerUser(username, email, password, role);
    }

    public UserEntity findByEmail(String email) {
        return repo.findByEmail(email);
    }

    public LiveData<List<UserEntity>> getAllUsersLive() {
        return repo.getAllUsersLive();
    }

    public void deleteUser(UserEntity user) {
        repo.deleteUser(user);
    }

    public void updateUser(UserEntity user) {
        repo.updateUser(user);
    }
}