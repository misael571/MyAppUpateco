package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {
    // Variables de estado
    private int cantidad = 0;
    private TextView txtCantidad;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        //1. Vincular componentes
        txtCantidad = findViewById(R.id.txt_cantidad);
        Button btnMas = findViewById(R.id.btn_mas);
        Button btnMenos = findViewById(R.id.btn_menos);
        Button btnConfirma = findViewById(R.id.btn_confirma);

        // 2. Programar funcionalidad
        btnMas.setOnClickListener(v ->{
            cantidad++;
            txtCantidad.setText(String.valueOf(cantidad));
        });

        btnMenos.setOnClickListener(v-> {
            if (cantidad > 0) cantidad--;
            txtCantidad.setText(String.valueOf(cantidad));
        });

        btnConfirma.setOnClickListener(v -> {
            // Intent(ContextoActual, ClaseDestino.class)
            android.content.Intent intent = new android.content.Intent(DetailActivity.this, PayActivity.class);
            startActivity(intent);
        });

        Button btnVolver = findViewById(R.id.btn_volver);
        // finish() destruye la actividad actual y vuelve a la anterior
        btnVolver.setOnClickListener(v -> finish());
    }
}