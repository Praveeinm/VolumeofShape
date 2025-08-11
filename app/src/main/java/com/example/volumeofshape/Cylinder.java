package com.example.volumeofshape;

import android.annotation.SuppressLint;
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

public class Cylinder extends AppCompatActivity {

    EditText radius, height;
    Button button;
    TextView result;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cylinder);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        radius = findViewById(R.id.radius);
        height = findViewById(R.id.height);
        button = findViewById(R.id.button);
        result = findViewById(R.id.result);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String r = radius.getText().toString();
                String h = height.getText().toString();

                if (!r.isEmpty() && !h.isEmpty()) {
                    try {
                        double rad = Double.parseDouble(r);
                        double hei = Double.parseDouble(h);
                        double volume = Math.PI * rad * rad * hei;
                        result.setText("Volume of Cylinder: " + String.format("%.2f", volume));
                    } catch (NumberFormatException e) {
                        result.setText("Invalid input.");
                    }
                } else {
                    result.setText("Enter radius and height.");
                }
            }
        });
    }
}
