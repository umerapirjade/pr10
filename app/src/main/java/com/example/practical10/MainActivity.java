package com.example.practical10;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;

public class MainActivity extends AppCompatActivity {

    private static final String FILE_NAME = "data.txt";

    private EditText editTextData;
    private Button btnWrite;
    private Button btnRead;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextData = findViewById(R.id.editTextData);
        btnWrite     = findViewById(R.id.btnWrite);
        btnRead      = findViewById(R.id.btnRead);
        tvResult     = findViewById(R.id.tvResult);

        btnWrite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                writeToInternalStorage();
            }
        });

        btnRead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                readFromInternalStorage();
            }
        });
    }

    private void writeToInternalStorage() {
        String data = editTextData.getText().toString().trim();

        if (data.isEmpty()) {
            Toast.makeText(this, "Please enter some data first", Toast.LENGTH_SHORT).show();
            return;
        }

        try (FileOutputStream fos = openFileOutput(FILE_NAME, MODE_PRIVATE)) {
            fos.write(data.getBytes());
            Toast.makeText(this, "Data written successfully!", Toast.LENGTH_SHORT).show();
            editTextData.setText("");
        } catch (Exception e) {
            Toast.makeText(this, "Write failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void readFromInternalStorage() {
        StringBuilder sb = new StringBuilder();

        try (FileInputStream fis = openFileInput(FILE_NAME);
             BufferedReader reader = new BufferedReader(new InputStreamReader(fis))) {

            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }

            String content = sb.toString().trim();
            tvResult.setText(content.isEmpty() ? "(file is empty)" : content);

        } catch (Exception e) {
            tvResult.setText("Read failed: " + e.getMessage());
        }
    }
}
