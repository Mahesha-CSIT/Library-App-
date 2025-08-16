package com.example.libraryapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Return_history extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_return_history);
        TextView return_historycheck = findViewById(R.id.return_historycheck);


        String returns = "• 05 Feb 2024 - 'The Alchemist- Paul Coelho' - Returned on time\n"
                + "• 10 Apr 2024 - 'It start with us - Coolen Hoover ' - Returned late\n"
                + "• 22 Jul 2024 - 'Database Systems' - Returned in good condition";

        return_historycheck.setText(returns);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_return), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}