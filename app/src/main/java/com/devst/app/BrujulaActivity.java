package com.devst.app;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class BrujulaActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor accelerometer;
    private Sensor magnetometer;
    
    private ImageView imgBrujula;
    private TextView tvGrados, tvDireccion;
    
    private float[] gravityValues = new float[3];
    private float[] magneticValues = new float[3];
    private float currentDegree = 0f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_brujula);

        Toolbar toolbar = findViewById(R.id.toolbarBrujula);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Brújula Digital");
        }

        imgBrujula = findViewById(R.id.imgBrujula);
        tvGrados = findViewById(R.id.tvGrados);
        tvDireccion = findViewById(R.id.tvDireccion);

        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        
        if (sensorManager != null) {
            accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
            magnetometer = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD);
            
            if (accelerometer == null || magnetometer == null) {
                Toast.makeText(this, "Sensores no disponibles en este dispositivo", Toast.LENGTH_LONG).show();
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
        if (magnetometer != null) {
            sensorManager.registerListener(this, magnetometer, SensorManager.SENSOR_DELAY_GAME);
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
            gravityValues = event.values.clone();
        }
        
        if (event.sensor.getType() == Sensor.TYPE_MAGNETIC_FIELD) {
            magneticValues = event.values.clone();
        }

        float[] R = new float[9];
        float[] I = new float[9];
        
        if (SensorManager.getRotationMatrix(R, I, gravityValues, magneticValues)) {
            float[] orientation = new float[3];
            SensorManager.getOrientation(R, orientation);
            
            float azimuth = (float) Math.toDegrees(orientation[0]);
            azimuth = (azimuth + 360) % 360;

            tvGrados.setText(String.format("%.1f°", azimuth));
            tvDireccion.setText(obtenerDireccion(azimuth));

            RotateAnimation rotateAnimation = new RotateAnimation(
                    currentDegree,
                    -azimuth,
                    Animation.RELATIVE_TO_SELF, 0.5f,
                    Animation.RELATIVE_TO_SELF, 0.5f
            );
            
            rotateAnimation.setDuration(200);
            rotateAnimation.setFillAfter(true);
            
            imgBrujula.startAnimation(rotateAnimation);
            currentDegree = -azimuth;
        }
    }

    private String obtenerDireccion(float azimuth) {
        if (azimuth >= 337.5 || azimuth < 22.5) return "Norte ⬆️";
        if (azimuth >= 22.5 && azimuth < 67.5) return "Noreste ↗️";
        if (azimuth >= 67.5 && azimuth < 112.5) return "Este ➡️";
        if (azimuth >= 112.5 && azimuth < 157.5) return "Sureste ↘️";
        if (azimuth >= 157.5 && azimuth < 202.5) return "Sur ⬇️";
        if (azimuth >= 202.5 && azimuth < 247.5) return "Suroeste ↙️";
        if (azimuth >= 247.5 && azimuth < 292.5) return "Oeste ⬅️";
        if (azimuth >= 292.5 && azimuth < 337.5) return "Noroeste ↖️";
        return "Desconocido";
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
