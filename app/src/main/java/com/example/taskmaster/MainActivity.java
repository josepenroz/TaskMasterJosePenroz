package com.example.taskmaster;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;



public class MainActivity extends AppCompatActivity {

    private Button btnComenzar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_main);


        btnComenzar = findViewById(R.id.btn_comenzar);


        btnComenzar.setOnClickListener(v -> {


            Intent intent = new Intent(MainActivity.this, ActivityTareas.class);


            startActivity(intent);
        });
    }
}