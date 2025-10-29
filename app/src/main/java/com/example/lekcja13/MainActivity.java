package com.example.lekcja13;

import android.content.SharedPreferences;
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

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "MyPrefsFile";
    private static final String DATA_KEY = "UserInputData";

    private EditText edit;
    private Button buttonSave;
    private Button buttonLoad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edit = findViewById(R.id.edit);
        buttonSave = findViewById(R.id.buttonSave);
        buttonLoad = findViewById(R.id.buttonLoad);

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Uzyskaj dostęp do SharedPreferences i jego Editora
                SharedPreferences.Editor editor = getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit();

                // 2. Włóż dane do Editora
                editor.putString(DATA_KEY, edit.getText().toString());

                // 3. Zapisz zmiany
                editor.apply();

                Toast.makeText(MainActivity.this, "Dane zapisane!", Toast.LENGTH_SHORT).show();
            }
        });

        // --- Logika odczytu ---
        buttonLoad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Uzyskaj dostęp do SharedPreferences
                SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

                // 2. Odczytaj dane, podając klucz i wartość domyślną
                String savedData = prefs.getString(DATA_KEY, "Brak zapisanych danych.");

                // 3. Ustaw odczytane dane w EditText
                edit.setText(savedData);

                Toast.makeText(MainActivity.this, "Dane wczytane!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}