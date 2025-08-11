package com.example.volumeofshape;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;

public class Cube extends AppCompatActivity {

    EditText editText;
    Button button;
    TextView result, title;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cube);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editText = findViewById(R.id.editText);
        button = findViewById(R.id.button);
        result = findViewById(R.id.result);
        title = findViewById(R.id.textView);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sideText = editText.getText().toString();
                if (!sideText.isEmpty()) {
                    try {
                        double side = Double.parseDouble(sideText);
                        double volume = Math.pow(side, 3);
                        result.setText("Volume of Cube: " + String.format("%.2f", volume));
                    } catch (NumberFormatException e) {
                        result.setText("Invalid input.");
                    }
                } else {
                    result.setText("Enter side length.");
                }
            }
        });
    }
}
