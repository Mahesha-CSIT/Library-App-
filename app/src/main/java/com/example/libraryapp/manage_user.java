package com.example.libraryapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class manage_user extends AppCompatActivity {

    Button reset1, delete1, reset2, delete2, reset3, delete3, reset4, delete4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manage_user);

        // Buttons linked to layout
        reset1 = findViewById(R.id.reset1);
        delete1 = findViewById(R.id.delete1);
        reset2 = findViewById(R.id.reset2);
        delete2 = findViewById(R.id.delete2);
        reset3 = findViewById(R.id.reset3);
        delete3 = findViewById(R.id.delete3);
        reset4 = findViewById(R.id.reset4);
        delete4 = findViewById(R.id.delete4);

        // User 1: Thomas
        reset1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(manage_user.this, "Password reset for Thomas", Toast.LENGTH_SHORT).show();
            }
        });

        delete1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(manage_user.this, "User Thomas deleted", Toast.LENGTH_SHORT).show();
            }
        });

        // User 2: Sojoni Ahmed
        reset2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(manage_user.this, "Password reset for Sojoni Ahmed", Toast.LENGTH_SHORT).show();
            }
        });

        delete2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(manage_user.this, "User Sojoni Ahmed deleted", Toast.LENGTH_SHORT).show();
            }
        });

        // User 3: Alina Haque
        reset3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(manage_user.this, "Password reset for Alina Haque", Toast.LENGTH_SHORT).show();
            }
        });

        delete3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(manage_user.this, "User Alina Haque deleted", Toast.LENGTH_SHORT).show();
            }
        });

        // User 4-Ariyan Chowdhury
        reset4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(manage_user.this, "Password reset for User 4", Toast.LENGTH_SHORT).show();
            }
        });

        delete4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(manage_user.this, "User 4 deleted", Toast.LENGTH_SHORT).show();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.manage_user), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
