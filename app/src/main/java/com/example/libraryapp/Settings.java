package com.example.libraryapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;


public class Settings extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_settings);
        Button btnChangePassword = findViewById(R.id.btn_change_password);
        Button btnEditProfile = findViewById(R.id.btn_edit_profile);
        Switch switchDarkMode = findViewById(R.id.switch_dark_mode);

        //set on click listeners
        btnChangePassword.setOnClickListener(v -> {
            Toast.makeText(this, "Change Password clicked", Toast.LENGTH_SHORT).show();
        });
        btnEditProfile.setOnClickListener(v -> {
            Toast.makeText(this, "Edit Profile clicked", Toast.LENGTH_SHORT).show();
        });
        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(Settings.this, "Dark mode enabled", Toast.LENGTH_SHORT).show();
                //dark mode enabled clicked
            } else {
                Toast.makeText(Settings.this, "Dark mode disabled", Toast.LENGTH_SHORT).show();
                //dark mode disable clicked
            }
        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_setting), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}