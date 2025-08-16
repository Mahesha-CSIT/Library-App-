package com.example.libraryapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class searchbook extends AppCompatActivity {

    EditText editTextSearch;
    Button buttonSearch;
    TextView textViewResults;

    String[] bookTitles = {
            "Deyal-Humayun Ahmed",
            "Think like a Monk - Jayshetty",
            "1975-Nelson Mendela",
            "Art of War - John Delton",
            "IKIGAI-Yun soo",
            "The Power of Now - Erkhant Tolle"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_searchbook);

        editTextSearch = findViewById(R.id.editTextSearch);
        buttonSearch = findViewById(R.id.buttonSearch);
        textViewResults = findViewById(R.id.textViewResults);

        buttonSearch.setOnClickListener(v -> {
            String query = editTextSearch.getText().toString().toLowerCase();
            StringBuilder foundBooks = new StringBuilder();

            for (String title : bookTitles) {
                if (title.toLowerCase().contains(query)) {
                    foundBooks.append(title).append("\n");
                }
            }

            if (foundBooks.length() > 0) {
                textViewResults.setText(foundBooks.toString());
            } else {
                textViewResults.setText("No books found.");
            }
        });
    }
}
