package com.devst.app;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class PerfilActivity extends AppCompatActivity {

    private TextView tvEmailPerfil;
    private EditText edtNombrePerfil;
    private Button btnGuardar, btnCancelar;
    private String emailUsuario = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_perfil);

        // Referencias
        tvEmailPerfil = findViewById(R.id.tvEmailPerfil);
        edtNombrePerfil = findViewById(R.id.edtNombrePerfil);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnCancelar = findViewById(R.id.btnCancelar);

        // Recibir datos del Intent
        emailUsuario = getIntent().getStringExtra("email_usuario");
        if (emailUsuario == null) emailUsuario = "";
        
        tvEmailPerfil.setText(emailUsuario);

        // Botón Guardar
        btnGuardar.setOnClickListener(v -> {
            String nombre = edtNombrePerfil.getText().toString().trim();
            
            if (TextUtils.isEmpty(nombre)) {
                edtNombrePerfil.setError("Ingresa tu nombre");
                edtNombrePerfil.requestFocus();
                return;
            }
            
            if (nombre.length() < 3) {
                edtNombrePerfil.setError("Mínimo 3 caracteres");
                edtNombrePerfil.requestFocus();
                return;
            }

            Intent resultIntent = new Intent();
            resultIntent.putExtra("nombre_editado", nombre);
            setResult(RESULT_OK, resultIntent);
            
            Toast.makeText(this, "Perfil actualizado", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnCancelar.setOnClickListener(v -> finish());
    }
}