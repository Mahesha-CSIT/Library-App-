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

public class generate_report extends AppCompatActivity {
    EditText customReport;
    Button saveReportBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_generate_report);

        //id and views typed
        customReport = findViewById(R.id.customReport);
        saveReportBtn = findViewById(R.id.saveReportBtn);
        //on click listener
        saveReportBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String report = customReport.getText().toString();
                if (!report.isEmpty()) {
                    Toast.makeText(generate_report.this, "Report Saved", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(generate_report.this, "Please write a reason first..", Toast.LENGTH_SHORT).show();
                }
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.report_layout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
