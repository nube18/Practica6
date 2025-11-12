package com.example.practica6.ui;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.practica6.MainActivity;
import com.example.practica6.R;

public class MainActivity2 extends AppCompatActivity {

    private TextView tCorreo;
    private Button btDesconectar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        tCorreo = findViewById(R.id.tCorreo);
        btDesconectar = findViewById(R.id.btDesconectar);

        String correo = getIntent().getStringExtra("usuario");
        tCorreo.setText(correo);

        btDesconectar.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}