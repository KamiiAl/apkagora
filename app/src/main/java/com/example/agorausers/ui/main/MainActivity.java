package com.example.agorausers.ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.agorausers.R;
import com.example.agorausers.util.SessionManager;
import com.example.agorausers.ui.auth.LoginActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private Button btnAdminUsers, btnLogout;
    private SessionManager session;
    private TextView tvInfo;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvInfo = findViewById(R.id.tvInfo);
        tvInfo.setText("Información cargada");


        tvWelcome = findViewById(R.id.tvWelcome);
        btnAdminUsers = findViewById(R.id.btnAdminUsers);
        btnLogout = findViewById(R.id.btnLogout);

        session = new SessionManager(this);

        // Si no está logueado enviar a Login
        if (!session.isLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        // Mostrar información básica desde SessionManager (evita conversiones y búsquedas inseguras)
        String role = session.getUserRole();
        long userId = session.getUserId();

        String welcomeText = "Bienvenido";
        if (role != null) {
            welcomeText += " - Rol: " + role;
        }
        welcomeText += " (id: " + userId + ")";
        tvWelcome.setText(welcomeText);

        // Mostrar u ocultar botón de administración según rol
        if ("ADMIN".equals(role)) {
            btnAdminUsers.setVisibility(View.VISIBLE);
        } else {
            btnAdminUsers.setVisibility(View.GONE);
        }

        btnAdminUsers.setOnClickListener(v -> {
            // Abrir pantalla de administración de usuarios (asegúrate de tener Activity registrada)
            Intent i = new Intent(this, com.example.agorausers.ui.main.AdminUsersActivity.class);
            startActivity(i);
        });

        btnLogout.setOnClickListener(v -> {
            session.clearSession();
            Intent i = new Intent(this, LoginActivity.class);
            startActivity(i);
            finish();
        });
    }
}
