package com.example.libraryapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Add_book extends AppCompatActivity {

    EditText editTitle, editAuthor, editISBN, editPublisher, editYear,add_book_to_user;
    Button btnAddBook;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_book);

        editTitle = findViewById(R.id.editTitle);
        editAuthor = findViewById(R.id.editAuthor);
        editISBN = findViewById(R.id.editISBN);
        editPublisher = findViewById(R.id.editPublisher);
        editYear = findViewById(R.id.editYear);
        add_book_to_user=findViewById(R.id.add_book_to_user);
        btnAddBook = findViewById(R.id.btnAddBook);



        btnAddBook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = editTitle.getText().toString().trim();
                String author = editAuthor.getText().toString().trim();
                String isbn = editISBN.getText().toString().trim();
                String publisher = editPublisher.getText().toString().trim();
                String year = editYear.getText().toString().trim();
                String user = add_book_to_user.getText().toString().trim();


                if (title.isEmpty() || author.isEmpty() || isbn.isEmpty() || publisher.isEmpty() || year.isEmpty()) {
                    Toast.makeText(Add_book.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(Add_book.this, "Book \"" + title + "\" added successfully!", Toast.LENGTH_LONG).show();

                    // Clear the input fields
                    editTitle.setText("");
                    editAuthor.setText("");
                    editISBN.setText("");
                    editPublisher.setText("");
                    editYear.setText("");
                    add_book_to_user.setText("");
                }
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.add_main ), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
