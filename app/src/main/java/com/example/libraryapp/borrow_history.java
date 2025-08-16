package com.example.libraryapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class borrow_history extends AppCompatActivity {

    TextView textViewBorrowHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_borrowhistory);

        textViewBorrowHistory = findViewById(R.id.textViewBorrowHistory);

        // Sample borrow history data
        String history = "1. Deyal - Humayun Ahmed\nBorrowed: 10 July 2025\nReturned: 20 July 2025\n\n"
                + "2. IKIGAI - Yukari Mitsuhashi\nBorrowed: 25 July 2025\nReturned: Not returned yet\n\n"
                + "3. Think Like a Monk - Jay Shetty\nBorrowed: 02 August 2025\nReturned: Pending\n";

        textViewBorrowHistory.setText(history);
    }
}
