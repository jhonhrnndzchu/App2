package com.devst.app;

import android.os.Bundle;
import android.provider.Settings;
import android.view.WindowManager;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class BrilloActivity extends AppCompatActivity {

    private SeekBar seekBarBrillo;
    private TextView tvBrillo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_brillo);

        Toolbar toolbar = findViewById(R.id.toolbarBrillo);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Control de Brillo");
        }

        seekBarBrillo = findViewById(R.id.seekBarBrillo);
        tvBrillo = findViewById(R.id.tvBrillo);

        // Obtener brillo actual
        try {
            int brightness = Settings.System.getInt(
                getContentResolver(), 
                Settings.System.SCREEN_BRIGHTNESS
            );
            seekBarBrillo.setProgress(brightness);
            tvBrillo.setText("Brillo: " + (brightness * 100 / 255) + "%");
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
        }

        seekBarBrillo.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                WindowManager.LayoutParams layoutParams = getWindow().getAttributes();
                layoutParams.screenBrightness = progress / 255.0f;
                getWindow().setAttributes(layoutParams);
                
                tvBrillo.setText("Brillo: " + (progress * 100 / 255) + "%");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}