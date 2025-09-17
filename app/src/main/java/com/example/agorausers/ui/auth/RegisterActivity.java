package com.example.agorausers.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.agorausers.R;
import com.example.agorausers.data.local.UserEntity;
import com.example.agorausers.util.SessionManager;
import com.example.agorausers.viewmodel.UserViewModel;

public class RegisterActivity extends AppCompatActivity {

    private EditText etUsername, etEmail, etPassword;
    private Spinner spinnerRole;
    private Button btnRegister;
    private TextView tvToLogin;
    private UserViewModel vm;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etUsername = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        spinnerRole = findViewById(R.id.spinnerRole);
        btnRegister = findViewById(R.id.btnRegister);
        tvToLogin = findViewById(R.id.tvToLogin);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"USER","ADMIN"});
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRole.setAdapter(adapter);

        vm = new ViewModelProvider(this).get(UserViewModel.class);
        session = new SessionManager(this);

        tvToLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, com.example.agorausers.ui.auth.LoginActivity.class));
            finish();
        });

        btnRegister.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String role = spinnerRole.getSelectedItem().toString();

            if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            if (vm.findByEmail(email) != null) {
                Toast.makeText(this, "El correo ya está registrado", Toast.LENGTH_SHORT).show();
                return;
            }

            long id = vm.registerUser(username, email, password, role);
            if (id > 0) {
                Toast.makeText(this, "Registro correcto", Toast.LENGTH_SHORT).show();
                // iniciar sesión automáticamente
                UserEntity created = vm.findByEmail(email);
                session.saveSession(created.id, created.role);
                startActivity(new Intent(this, com.example.agorausers.ui.main.MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Error al registrar", Toast.LENGTH_SHORT).show();
            }
        });
    }
}