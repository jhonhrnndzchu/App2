package com.devst.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class TemperaturaActivity extends AppCompatActivity implements SensorEventListener {

    private TextView tvTempCPU, tvTempBateria, tvTempAmbiente, tvInfoDispositivo;
    private SensorManager sensorManager;
    private Sensor sensorTemperatura;
    private Timer timer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_temperatura);

        Toolbar toolbar = findViewById(R.id.toolbarTemperatura);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Temperatura del Sistema");
        }

        tvTempCPU = findViewById(R.id.tvTempCPU);
        tvTempBateria = findViewById(R.id.tvTempBateria);
        tvTempAmbiente = findViewById(R.id.tvTempAmbiente);
        tvInfoDispositivo = findViewById(R.id.tvInfoDispositivo);

        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        
        // Intentar obtener sensor de temperatura ambiente
        if (sensorManager != null) {
            sensorTemperatura = sensorManager.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE);
            if (sensorTemperatura == null) {
                tvTempAmbiente.setText("🌡️ Temperatura Ambiente: Sensor no disponible");
            }
        }

        mostrarInformacionDispositivo();
        iniciarMonitoreo();
    }

    private void mostrarInformacionDispositivo() {
        String info = "📱 " + Build.MANUFACTURER + " " + Build.MODEL + "\n" +
                     "🤖 Android " + Build.VERSION.RELEASE + " (SDK " + Build.VERSION.SDK_INT + ")";
        tvInfoDispositivo.setText(info);
    }

    private void iniciarMonitoreo() {
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                runOnUiThread(() -> {
                    actualizarTemperaturas();
                });
            }
        }, 0, 2000); // Actualizar cada 2 segundos
    }

    private void actualizarTemperaturas() {
        // Temperatura de la batería
        Intent batteryIntent = registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        if (batteryIntent != null) {
            int temp = batteryIntent.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1);
            if (temp != -1) {
                float tempCelsius = temp / 10.0f;
                String estado = "";
                int color = getResources().getColor(android.R.color.holo_green_dark);
                
                if (tempCelsius > 45) {
                    estado = " ⚠️ CALIENTE";
                    color = getResources().getColor(android.R.color.holo_red_dark);
                } else if (tempCelsius > 35) {
                    estado = " ⚡ TEMPLADA";
                    color = getResources().getColor(android.R.color.holo_orange_dark);
                } else {
                    estado = " ✅ NORMAL";
                }
                
                tvTempBateria.setText(String.format("🔋 Batería: %.1f°C%s", tempCelsius, estado));
                tvTempBateria.setTextColor(color);
            }
        }

        // Temperatura del CPU (intentar leer de archivos del sistema)
        float cpuTemp = leerTemperaturaCPU();
        if (cpuTemp > 0) {
            String estadoCPU = "";
            int colorCPU = getResources().getColor(android.R.color.holo_green_dark);
            
            if (cpuTemp > 70) {
                estadoCPU = " 🔥 MUY CALIENTE";
                colorCPU = getResources().getColor(android.R.color.holo_red_dark);
            } else if (cpuTemp > 50) {
                estadoCPU = " ⚠️ CALIENTE";
                colorCPU = getResources().getColor(android.R.color.holo_orange_dark);
            } else {
                estadoCPU = " ✅ NORMAL";
            }
            
            tvTempCPU.setText(String.format("🖥️ CPU: %.1f°C%s", cpuTemp, estadoCPU));
            tvTempCPU.setTextColor(colorCPU);
        } else {
            tvTempCPU.setText("🖥️ CPU: No disponible en este dispositivo");
        }
    }

    private float leerTemperaturaCPU() {
        // Intentar leer temperatura del CPU desde archivos del sistema
        String[] posiblesRutas = {
            "/sys/class/thermal/thermal_zone0/temp",
            "/sys/class/thermal/thermal_zone1/temp",
            "/sys/devices/virtual/thermal/thermal_zone0/temp",
            "/sys/devices/virtual/thermal/thermal_zone1/temp",
            "/sys/class/hwmon/hwmon0/temp1_input",
            "/sys/class/hwmon/hwmon1/temp1_input"
        };

        for (String ruta : posiblesRutas) {
            File archivo = new File(ruta);
            if (archivo.exists() && archivo.canRead()) {
                try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
                    String linea = reader.readLine();
                    if (linea != null) {
                        float temp = Float.parseFloat(linea);
                        // La temperatura suele estar en miligrados (dividir por 1000)
                        if (temp > 1000) {
                            temp = temp / 1000.0f;
                        }
                        // Validar que sea un valor razonable
                        if (temp > 0 && temp < 150) {
                            return temp;
                        }
                    }
                } catch (IOException | NumberFormatException e) {
                    // Intentar con el siguiente archivo
                }
            }
        }
        return -1; // No se pudo leer
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (sensorTemperatura != null) {
            sensorManager.registerListener(this, sensorTemperatura, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) {
            timer.cancel();
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_AMBIENT_TEMPERATURE) {
            float tempAmbiente = event.values[0];
            tvTempAmbiente.setText(String.format("🌡️ Temperatura Ambiente: %.1f°C", tempAmbiente));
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
