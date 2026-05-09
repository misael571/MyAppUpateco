package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;

//import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

    
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Vincular componentes
        Button btnVerMas = findViewById(R.id.btn_ver_mas);
        //Button btncomprar = findViewById(R.id.btn_comprar);

        // 2. Programar funcionalidad

        btnVerMas.setOnClickListener(v -> {
            // Intent(ContextoActual, ClaseDestino.class)
            android.content.Intent intent = new android.content.Intent(MainActivity.this, DetailActivity.class);
            startActivity(intent);
        });

        //btncomprar.setOnClickListener(v ->{
        //    Toast.makeText(this, "Pizza pedida: " + cantidad, Toast.LENGTH_SHORT).show();
        //});
    }
}