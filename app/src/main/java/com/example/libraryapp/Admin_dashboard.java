package com.example.libraryapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Admin_dashboard extends AppCompatActivity {
    CardView add_bookCard, remove_bookcard, manage_card, generate_reports, setting_card, logout_card;
    TextView dashboardTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_dashboard);

        // Find view by id
        add_bookCard = findViewById(R.id.add_bookcard);
        remove_bookcard = findViewById(R.id.remove_bookcard);
        manage_card = findViewById(R.id.manage_card);
        generate_reports = findViewById(R.id.generate_reports);
        setting_card = findViewById(R.id.setting_card);
        logout_card = findViewById(R.id.logout_card);
        dashboardTitle = findViewById(R.id.dashboard);

        // Set click listeners
        add_bookCard.setOnClickListener(v -> {
            Toast.makeText(this, "Opening Add Book", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Admin_dashboard.this, Add_book.class);
            startActivity(intent);
        });

        remove_bookcard.setOnClickListener(v -> {
            Toast.makeText(this, "Opening Remove Book", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Admin_dashboard.this, remove_book.class);
            startActivity(intent);
        });

        manage_card.setOnClickListener(v -> {
            Toast.makeText(this, "Opening Manage User", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Admin_dashboard.this, manage_user.class);
            startActivity(intent);
        });

        generate_reports.setOnClickListener(v -> {
            Toast.makeText(this, "Opening Generate reports", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Admin_dashboard.this, generate_report.class);
            startActivity(intent);
        });

        setting_card.setOnClickListener(v -> {
            Toast.makeText(this, "Opening Settings", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, Settings.class));
        });

        logout_card.setOnClickListener(v -> {
            Toast.makeText(this, "Logging out...", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        // Handle system window insets (status/navigation bars)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.admin_dashboard), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
