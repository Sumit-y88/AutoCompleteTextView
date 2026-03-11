package com.example.myautocompletetextview;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

        String langauges[] = {"C", "Java", "Kotlin", "Ruby", "C++", "Python", "ASP.NET"};
        AutoCompleteTextView autov;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ArrayAdapter adapter = new ArrayAdapter(this, android.R.layout.select_dialog_item, langauges );

        autov = findViewById(R.id.autov);
        autov.setThreshold(1);
        autov.setAdapter(adapter);
        autov.setTextColor(Color.BLUE);

    }
}