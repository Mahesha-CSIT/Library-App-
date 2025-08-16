package com.example.libraryapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Fine_history extends AppCompatActivity {
    TextView fineHistoryText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fine_history);

        fineHistoryText = findViewById(R.id.fine_historycheck);

        // Dummy fine history data
        String fines = "• 01 Jan 2024 - Late return - TK.20\n"
                + "• 15 Mar 2024 - Lost book - TK.150\n"
                + "• 03 Jun 2024 - Damaged cover - TK.50";

        fineHistoryText.setText(fines);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_fine), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}