package com.devst.app;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MovimientoActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor accelerometer;
    
    private TextView tvEstado, tvValorX, tvValorY, tvValorZ, tvMagnitud;
    private ProgressBar progressX, progressY, progressZ;
    
    private static final float UMBRAL_MOVIMIENTO = 15.0f;
    private int contadorSacudidas = 0;
    private long ultimaSacudida = 0;
    private static final int INTERVALO_SACUDIDA = 1000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movimiento);

        Toolbar toolbar = findViewById(R.id.toolbarMovimiento);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Detector de Movimiento");
        }

        tvEstado = findViewById(R.id.tvEstado);
        tvValorX = findViewById(R.id.tvValorX);
        tvValorY = findViewById(R.id.tvValorY);
        tvValorZ = findViewById(R.id.tvValorZ);
        tvMagnitud = findViewById(R.id.tvMagnitud);
        
        progressX = findViewById(R.id.progressX);
        progressY = findViewById(R.id.progressY);
        progressZ = findViewById(R.id.progressZ);

        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        
        if (sensorManager != null) {
            accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
            
            if (accelerometer == null) {
                Toast.makeText(this, "Acelerómetro no disponible", Toast.LENGTH_LONG).show();
                finish();
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (accelerometer != null) {
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_GAME);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            // Calcular magnitud del movimiento
            float magnitud = (float) Math.sqrt(x * x + y * y + z * z);
            
            // Actualizar UI
            tvValorX.setText(String.format("X: %.2f m/s²", x));
            tvValorY.setText(String.format("Y: %.2f m/s²", y));
            tvValorZ.setText(String.format("Z: %.2f m/s²", z));
            tvMagnitud.setText(String.format("Magnitud: %.2f m/s²", magnitud));

            // Actualizar barras de progreso (normalizar entre -20 y 20)
            progressX.setProgress((int) ((x + 20) * 2.5));
            progressY.setProgress((int) ((y + 20) * 2.5));
            progressZ.setProgress((int) ((z + 20) * 2.5));

            // Detectar sacudida
            float aceleracionNeta = magnitud - SensorManager.GRAVITY_EARTH;
            
            if (aceleracionNeta > UMBRAL_MOVIMIENTO) {
                long ahora = System.currentTimeMillis();
                
                if (ahora - ultimaSacudida > INTERVALO_SACUDIDA) {
                    contadorSacudidas++;
                    ultimaSacudida = ahora;
                    
                    tvEstado.setText("🔴 ¡MOVIMIENTO DETECTADO! 🔴\nSacudidas: " + contadorSacudidas);
                    tvEstado.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                }
            } else {
                tvEstado.setText("🟢 Dispositivo Estable");
                tvEstado.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // No es necesario implementar
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
