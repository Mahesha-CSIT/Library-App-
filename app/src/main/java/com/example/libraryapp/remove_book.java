package com.example.libraryapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class remove_book extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_remove_book);

        // EditText and Button setup
        EditText userEditText = findViewById(R.id.user_name_book_to_remove);
        EditText isbnEditText = findViewById(R.id.remove_book_option);
        Button btnRemove = findViewById(R.id.btn_remove);

        // Set click listener
        btnRemove.setOnClickListener(v -> {
            String username = userEditText.getText().toString().trim();
            String isbn = isbnEditText.getText().toString().trim();

            if (username.isEmpty() || isbn.isEmpty()) {
                Toast.makeText(remove_book.this, "Please fill in both fields", Toast.LENGTH_SHORT).show();
            } else {

                Toast.makeText(remove_book.this,
                        "Book with ISBN " + isbn + " removed from user " + username,
                        Toast.LENGTH_LONG).show();


                userEditText.setText("");
                isbnEditText.setText("");
            }
        });

        // Edge-to-edge padding fix
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.remove_book_option), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
