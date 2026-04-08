package com.example.android_studio_technical_vocabulary;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Alphabet extends AppCompatActivity {

    Button botonA;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alphabet);
        botonA = findViewById(R.id.btnA);
        botonA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent iraA = new Intent(Alphabet.this, A.class);
                startActivity(iraA);
            }
        });
    }
}