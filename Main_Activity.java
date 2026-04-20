package com.example.lab9;

import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    private EditText editText;
    private TextView textView;
    private final String FILE_NAME = "mojplik.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        editText = findViewById(R.id.editTextInput);
        textView = findViewById(R.id.textViewDisplay);
        Button btnCreate = findViewById(R.id.btnCreate);
        Button btnRead = findViewById(R.id.btnRead);
        Button btnDelete = findViewById(R.id.btnDelete);

    
        btnCreate.setOnClickListener(v -> createFile(editText.getText().toString()));
        btnRead.setOnClickListener(v -> readFile());
        btnDelete.setOnClickListener(v -> deleteFileMethod());
    }


    public void createFile(String text) {
        try {
            FileOutputStream fos = openFileOutput(FILE_NAME, Context.MODE_PRIVATE);
            fos.write(text.getBytes());
            fos.close();
            Toast.makeText(this, "Zapisano tekst!", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void readFile() {
        try {
            FileInputStream fis = openFileInput(FILE_NAME);
            int i;
            StringBuilder sb = new StringBuilder();
            while ((i = fis.read()) != -1) {
                sb.append((char) i);
            }
            fis.close();
            textView.setText(sb.toString());
        } catch (IOException e) {
            textView.setText("Plik nie istnieje!");
        }
    }

    public void deleteFileMethod() {
        deleteFile(FILE_NAME);
        Toast.makeText(this, "Plik usunięty", Toast.LENGTH_SHORT).show();
        textView.setText("");
    }
}
