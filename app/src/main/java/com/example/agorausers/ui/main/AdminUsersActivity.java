package com.example.agorausers.ui.main;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.agorausers.R;
import com.example.agorausers.data.local.UserEntity;
import com.example.agorausers.viewmodel.UserViewModel;

import java.util.List;

public class AdminUsersActivity extends AppCompatActivity {

    private RecyclerView rvUsers;
    private UserViewModel vm;
    private UsersAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_users);

        rvUsers = findViewById(R.id.rvUsers);
        rvUsers.setLayoutManager(new LinearLayoutManager(this));

        vm = new UserViewModel(getApplication());
        adapter = new UsersAdapter();
        rvUsers.setAdapter(adapter);

        vm.getAllUsersLive().observe(this, new Observer<List<UserEntity>>() {
            @Override
            public void onChanged(List<UserEntity> userEntities) {
                adapter.setUsers(userEntities);
            }
        });
    }
}