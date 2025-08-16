package com.example.libraryapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText username_login = findViewById(R.id.username_login);
        EditText password_login = findViewById(R.id.password_login);
        MaterialButton login_btn = findViewById(R.id.login_btn);
        TextView signup_link = findViewById(R.id.signup_link);

        // Signup link click listener
        signup_link.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SignupActivity.class);
            startActivity(intent);
        });

        // Login button click listener
        login_btn.setOnClickListener(v -> {
            String username = username_login.getText().toString().trim();
            String password = password_login.getText().toString().trim();

            if (username.equals("admin") && password.equals("admin123")) {
                // Admin login
                Toast.makeText(MainActivity.this, "Welcome Admin " + username + "!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, Admin_dashboard.class);
                intent.putExtra("username", username);  // if you want to pass username
                startActivity(intent);
                finish();
            } else if (username.equals("Thomas332") && password.equals("1234")) {
                // Normal user login
                Toast.makeText(MainActivity.this, "Thanks for login, " + username + "!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, dashboard_user.class);
                intent.putExtra("username", username);  // pass username
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(MainActivity.this, "Invalid username or password!", Toast.LENGTH_SHORT).show();
            }


        });

        // Handle edge-to-edge padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
