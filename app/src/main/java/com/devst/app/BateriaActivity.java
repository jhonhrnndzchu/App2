package com.devst.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class BateriaActivity extends AppCompatActivity {

    private TextView tvPorcentaje, tvEstado, tvTemperatura, tvVoltaje, tvTecnologia, tvSalud;
    private ProgressBar progressBateria;
    
    private BroadcastReceiver batteryReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            actualizarInformacionBateria(intent);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bateria);

        Toolbar toolbar = findViewById(R.id.toolbarBateria);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Monitor de Batería");
        }

        tvPorcentaje = findViewById(R.id.tvPorcentaje);
        tvEstado = findViewById(R.id.tvEstado);
        tvTemperatura = findViewById(R.id.tvTemperatura);
        tvVoltaje = findViewById(R.id.tvVoltaje);
        tvTecnologia = findViewById(R.id.tvTecnologia);
        tvSalud = findViewById(R.id.tvSalud);
        progressBateria = findViewById(R.id.progressBateria);
    }

    @Override
    protected void onResume() {
        super.onResume();
        IntentFilter filter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        registerReceiver(batteryReceiver, filter);
    }

    @Override
    protected void onPause() {
        super.onPause();
        unregisterReceiver(batteryReceiver);
    }

    private void actualizarInformacionBateria(Intent intent) {
        // Nivel de batería
        int level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
        int scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1);
        int percentage = (int) ((level / (float) scale) * 100);

        // Estado de carga
        int status = intent.getIntExtra(BatteryManager.EXTRA_STATUS, -1);
        boolean isCharging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
                           status == BatteryManager.BATTERY_STATUS_FULL;

        // Tipo de carga
        int chargePlug = intent.getIntExtra(BatteryManager.EXTRA_PLUGGED, -1);
        String tipoConexion = "";
        if (chargePlug == BatteryManager.BATTERY_PLUGGED_AC) {
            tipoConexion = " (Corriente AC)";
        } else if (chargePlug == BatteryManager.BATTERY_PLUGGED_USB) {
            tipoConexion = " (USB)";
        } else if (chargePlug == BatteryManager.BATTERY_PLUGGED_WIRELESS) {
            tipoConexion = " (Inalámbrica)";
        }

        // Temperatura
        int temp = intent.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1);
        float tempCelsius = temp / 10.0f;

        // Voltaje
        int voltage = intent.getIntExtra(BatteryManager.EXTRA_VOLTAGE, -1);
        float voltageVolts = voltage / 1000.0f;

        // Tecnología
        String technology = intent.getStringExtra(BatteryManager.EXTRA_TECHNOLOGY);

        // Salud
        int health = intent.getIntExtra(BatteryManager.EXTRA_HEALTH, -1);
        String healthStr = obtenerEstadoSalud(health);

        // Actualizar UI
        tvPorcentaje.setText(percentage + "%");
        progressBateria.setProgress(percentage);

        String estadoTexto = isCharging ? "🔌 Cargando" + tipoConexion : "🔋 Descargando";
        tvEstado.setText(estadoTexto);

        tvTemperatura.setText(String.format("🌡️ Temperatura: %.1f°C", tempCelsius));
        tvVoltaje.setText(String.format("⚡ Voltaje: %.2fV", voltageVolts));
        tvTecnologia.setText("🔬 Tecnología: " + (technology != null ? technology : "N/A"));
        tvSalud.setText("❤️ Salud: " + healthStr);

        // Cambiar color según nivel
        int color;
        if (percentage > 60) {
            color = getResources().getColor(android.R.color.holo_green_dark);
        } else if (percentage > 20) {
            color = getResources().getColor(android.R.color.holo_orange_dark);
        } else {
            color = getResources().getColor(android.R.color.holo_red_dark);
        }
        tvPorcentaje.setTextColor(color);
    }

    private String obtenerEstadoSalud(int health) {
        switch (health) {
            case BatteryManager.BATTERY_HEALTH_GOOD:
                return "Buena";
            case BatteryManager.BATTERY_HEALTH_OVERHEAT:
                return "Sobrecalentada";
            case BatteryManager.BATTERY_HEALTH_DEAD:
                return "Muerta";
            case BatteryManager.BATTERY_HEALTH_OVER_VOLTAGE:
                return "Sobrevoltaje";
            case BatteryManager.BATTERY_HEALTH_COLD:
                return "Fría";
            case BatteryManager.BATTERY_HEALTH_UNSPECIFIED_FAILURE:
                return "Error no especificado";
            default:
                return "Desconocida";
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
