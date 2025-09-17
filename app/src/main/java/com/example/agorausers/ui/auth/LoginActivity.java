package com.example.agorausers.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.agorausers.R;
import com.example.agorausers.data.local.UserEntity;
import com.example.agorausers.util.PasswordUtil;
import com.example.agorausers.util.SessionManager;
import com.example.agorausers.viewmodel.UserViewModel;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvToRegister;
    private UserViewModel vm;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvToRegister = findViewById(R.id.tvToRegister);

        vm = new ViewModelProvider(this).get(UserViewModel.class);
        session = new SessionManager(this);

        tvToRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
            finish();
        });

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            UserEntity user = vm.findByEmail(email);
            if (user == null) {
                Toast.makeText(this, "Usuario no existe", Toast.LENGTH_SHORT).show();
                return;
            }

            String hashed = PasswordUtil.hashPassword(password, user.salt);
            if (hashed.equals(user.passwordHash)) {
                session.saveSession(user.id, user.role);
                Toast.makeText(this, "Ingreso correcto", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, com.example.agorausers.ui.main.MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show();
            }
        });
    }
}