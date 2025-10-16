package com.devst.app;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

public class UbicacionActivity extends AppCompatActivity {

    private TextView tvUbicacion;
    private Button btnObtenerUbicacion;
    private FusedLocationProviderClient fusedLocationClient;

    private final ActivityResultLauncher<String[]> permisoUbicacionLauncher =
        registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), result -> {
            Boolean fineLocation = result.get(Manifest.permission.ACCESS_FINE_LOCATION);
            Boolean coarseLocation = result.get(Manifest.permission.ACCESS_COARSE_LOCATION);
            
            if (Boolean.TRUE.equals(fineLocation) || Boolean.TRUE.equals(coarseLocation)) {
                obtenerUbicacion();
            } else {
                Toast.makeText(this, "Permiso de ubicación denegado", Toast.LENGTH_SHORT).show();
            }
        });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ubicacion);

        Toolbar toolbar = findViewById(R.id.toolbarUbicacion);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Mi Ubicación");
        }

        tvUbicacion = findViewById(R.id.tvUbicacion);
        btnObtenerUbicacion = findViewById(R.id.btnObtenerUbicacion);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        btnObtenerUbicacion.setOnClickListener(v -> verificarYObtenerUbicacion());
    }

    private void verificarYObtenerUbicacion() {
        boolean fineGranted = ContextCompat.checkSelfPermission(this, 
            Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;
        boolean coarseGranted = ContextCompat.checkSelfPermission(this, 
            Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED;
        
        if (fineGranted || coarseGranted) {
            obtenerUbicacion();
        } else {
            permisoUbicacionLauncher.launch(new String[]{
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            });
        }
    }

    private void obtenerUbicacion() {
        try {
            fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        double lat = location.getLatitude();
                        double lng = location.getLongitude();
                        
                        String ubicacionStr = "📍 UBICACIÓN ACTUAL\n\n" +
                                "Latitud: " + lat + "\n" +
                                "Longitud: " + lng + "\n\n" +
                                "Precisión: " + location.getAccuracy() + " metros";
                        
                        tvUbicacion.setText(ubicacionStr);
                    } else {
                        tvUbicacion.setText("⚠️ No se pudo obtener la ubicación.\nIntenta activar el GPS.");
                    }
                })
                .addOnFailureListener(e -> {
                    tvUbicacion.setText("❌ Error al obtener ubicación");
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
        } catch (SecurityException e) {
            Toast.makeText(this, "Error de permisos", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}