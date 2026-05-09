package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class PayActivity  extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle saveInstanceState) {
        super.onCreate(saveInstanceState);
        setContentView(R.layout.activity_pay);

        Button btnvolver = findViewById(R.id.btn_volver);
        // finish() destruye la actividad actual y vuelve a la anterior
        btnvolver.setOnClickListener(v -> finish());
    }

}
