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

public class
dashboard_user extends AppCompatActivity {
    CardView searchCard, borrowCard, returnCard, payCard, settingCard, logoutCard;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard_user);

        // Get the username from the intent
        String username = getIntent().getStringExtra("username");

        // Find the TextView and set welcome message
        TextView welcomeText = findViewById(R.id.dashboard);
        welcomeText.setText("Welcome, " + username + "!");
        //find view by id
        searchCard = findViewById(R.id.search_card);
        borrowCard = findViewById(R.id.borrow_card);
        returnCard = findViewById(R.id.return_card);
        payCard = findViewById(R.id.pay_card);
        settingCard = findViewById(R.id.setting_card);
        logoutCard = findViewById(R.id.logout_card);

        searchCard.setOnClickListener(v -> {
            Toast.makeText(this, "Search Book clicked", Toast.LENGTH_SHORT).show();
            // TODO: Start SearchBook activity here
        });

        borrowCard.setOnClickListener(v -> {
            Toast.makeText(this, "Borrow History clicked", Toast.LENGTH_SHORT).show();
            // TODO: Start BorrowHistory activity here
        });

        returnCard.setOnClickListener(v -> {
            Toast.makeText(this, "Return Book clicked", Toast.LENGTH_SHORT).show();
            // TODO: Start ReturnBook activity here
        });

        payCard.setOnClickListener(v -> {
            Toast.makeText(this, "Pay Fine clicked", Toast.LENGTH_SHORT).show();
            // TODO: Start PayFine activity here
        });

        settingCard.setOnClickListener(v -> {
            Toast.makeText(this, "Settings clicked", Toast.LENGTH_SHORT).show();
            // TODO: Start Settings activity here
        });

        logoutCard.setOnClickListener(v -> {
            Toast.makeText(this, "Logging out...", Toast.LENGTH_SHORT).show();
            //abar login screen a ashbe
            finish();
        });


        //appear when i click on search button
        searchCard.setOnClickListener(v -> {
            // Start SearchBook activity
            Intent intent = new Intent(dashboard_user.this, searchbook.class);
            startActivity(intent);
        });
        //history button card
        borrowCard.setOnClickListener(v -> {
            Toast.makeText(this, "Borrow History clicked", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(dashboard_user.this, borrow_history.class);
            startActivity(intent);
        });
        //pay fine card
        // Pay Fine (Fine History) button
        payCard.setOnClickListener(v -> {
            Toast.makeText(this, "Fine History clicked", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(dashboard_user.this, Fine_history.class);
            startActivity(intent);
        });
        //return card
        returnCard.setOnClickListener(v -> {
            Toast.makeText(this, "Return History clicked ", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(dashboard_user.this, Return_history.class);
            startActivity(intent);
        });
        //setting card

        settingCard.setOnClickListener(v -> {
            Toast.makeText(this, "Setting button clicked ", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(dashboard_user.this, Settings.class);
            startActivity(intent);
        });
        //logout card
        logoutCard.setOnClickListener(v -> {
            Toast.makeText(this, "Logging out...", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(dashboard_user.this,MainActivity.class);
            startActivity(intent);
            finish();
        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_dashboard), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
