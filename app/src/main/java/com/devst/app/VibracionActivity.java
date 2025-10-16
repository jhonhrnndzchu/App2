package com.devst.app;

import android.content.Context;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class VibracionActivity extends AppCompatActivity {

    private Vibrator vibrator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vibracion);

        Toolbar toolbar = findViewById(R.id.toolbarVibracion);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Control de Vibración");
        }

        vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);

        Button btnVibracionCorta = findViewById(R.id.btnVibracionCorta);
        Button btnVibracionLarga = findViewById(R.id.btnVibracionLarga);
        Button btnVibracionPatron = findViewById(R.id.btnVibracionPatron);

        btnVibracionCorta.setOnClickListener(v -> {
            if (vibrator != null && vibrator.hasVibrator()) {
                vibrator.vibrate(VibrationEffect.createOneShot(200, VibrationEffect.DEFAULT_AMPLITUDE));
            }
        });

        btnVibracionLarga.setOnClickListener(v -> {
            if (vibrator != null && vibrator.hasVibrator()) {
                vibrator.vibrate(VibrationEffect.createOneShot(1000, VibrationEffect.DEFAULT_AMPLITUDE));
            }
        });

        btnVibracionPatron.setOnClickListener(v -> {
            if (vibrator != null && vibrator.hasVibrator()) {
                // Patrón: espera, vibra, espera, vibra
                long[] pattern = {0, 200, 100, 200, 100, 200};
                vibrator.vibrate(VibrationEffect.createWaveform(pattern, -1));
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}