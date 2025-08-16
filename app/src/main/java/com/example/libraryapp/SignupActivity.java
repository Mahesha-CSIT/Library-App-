package com.example.libraryapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class SignupActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);

        EditText username = findViewById(R.id.username);
        EditText email = findViewById(R.id.email);
        EditText password = findViewById(R.id.password);
        EditText re_Password = findViewById(R.id.re_password);
        MaterialButton sign_upbtn = findViewById(R.id.sign_upbtn);
        TextView login_link = findViewById(R.id.login_link);
        //set on click buttons

        sign_upbtn.setOnClickListener(v -> {
            String userStr = username.getText().toString().trim();
            String emailStr = email.getText().toString().trim();
            String passStr = password.getText().toString().trim();
            String rePassStr = re_Password.getText().toString().trim();

            if (!passStr.equals(rePassStr)) {
                Toast.makeText(SignupActivity.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // Toast for successful signup
            Toast.makeText(SignupActivity.this, "Sign up successful!, " + userStr, Toast.LENGTH_SHORT).show();

            // Create intent once, pass username to dashboard_user
            Intent intent = new Intent(SignupActivity.this, dashboard_user.class);
            intent.putExtra("username", userStr);  // pass username
            startActivity(intent);
            finish();  // Close signup activity
        });

        login_link.setOnClickListener(v -> {
            Intent intent = new Intent(SignupActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
