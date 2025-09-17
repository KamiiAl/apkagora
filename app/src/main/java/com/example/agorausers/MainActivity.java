package com.example.agorausers; // <- ajusta al package real de tu proyecto

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;

public class MainActivity extends AppCompatActivity {

    private ActivityResultLauncher<String> requestPermissionLauncher;
    private TextView tvInfo; // referencia al TextView del layout

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // debe coincidir con el layout anterior

        // Edge-to-edge opcional
        WindowCompat.setDecorFitsSystemWindows(getWindow(), true);

        // Obtener referencia al TextView definido en activity_main.xml
        tvInfo = findViewById(R.id.tvInfo);

        // Inicializar el lanzador moderno para permisos
        requestPermissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                isGranted -> {
                    if (isGranted) {
                        onReadPhoneStateAllowed();
                    } else {
                        Toast.makeText(this, "Permiso READ_PHONE_STATE denegado. Algunas funciones no estarán disponibles.", Toast.LENGTH_LONG).show();
                        tvInfo.setText("Permiso denegado");
                    }
                }
        );

        // Verificar y solicitar permiso si es necesario
        checkAndRequestReadPhoneState();
    }

    private void checkAndRequestReadPhoneState() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_PHONE_STATE)
                == PackageManager.PERMISSION_GRANTED) {
            onReadPhoneStateAllowed();
        } else {
            requestPermissionLauncher.launch(Manifest.permission.READ_PHONE_STATE);
        }
    }

    private void onReadPhoneStateAllowed() {
        try {
            TelephonyManager tm = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
            if (tm == null) {
                tvInfo.setText("TelephonyManager no disponible");
                return;
            }

            int networkType;
            try {
                networkType = tm.getDataNetworkType();
            } catch (NoSuchMethodError | SecurityException e) {
                // Algunas versiones o permisos pueden lanzar; usar fallback
                networkType = TelephonyManager.NETWORK_TYPE_UNKNOWN;
            }

            String networkName = getNetworkTypeName(networkType);
            String info = "Network type: " + networkName + " (" + networkType + ")";
            tvInfo.setText(info);
        } catch (SecurityException se) {
            tvInfo.setText("Acceso bloqueado por permiso");
        } catch (Exception e) {
            tvInfo.setText("Error al obtener info de red");
        }
    }

    private String getNetworkTypeName(int type) {
        switch (type) {
            case TelephonyManager.NETWORK_TYPE_GPRS: return "GPRS";
            case TelephonyManager.NETWORK_TYPE_EDGE: return "EDGE";
            case TelephonyManager.NETWORK_TYPE_UMTS: return "UMTS";
            case TelephonyManager.NETWORK_TYPE_HSDPA: return "HSDPA";
            case TelephonyManager.NETWORK_TYPE_HSUPA: return "HSUPA";
            case TelephonyManager.NETWORK_TYPE_HSPA: return "HSPA";
            case TelephonyManager.NETWORK_TYPE_LTE: return "LTE";
            case TelephonyManager.NETWORK_TYPE_NR: return "5G";
            default: return "UNKNOWN";
        }
    }

    // No es necesario onRequestPermissionsResult si usas ActivityResultLauncher,
    // así evitamos problemas de firmas antiguas.
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        // Mantener la llamada a super por compatibilidad. Si da error, puedes eliminar este método.
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }
}
