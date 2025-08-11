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

public class Cuboid extends AppCompatActivity {

    EditText length, width, height;
    Button button;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cuboid);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        length = findViewById(R.id.length);
        width = findViewById(R.id.width);
        height = findViewById(R.id.height);
        button = findViewById(R.id.button);
        result = findViewById(R.id.result);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String l = length.getText().toString();
                String w = width.getText().toString();
                String h = height.getText().toString();

                if (!l.isEmpty() && !w.isEmpty() && !h.isEmpty()) {
                    try {
                        double len = Double.parseDouble(l);
                        double wid = Double.parseDouble(w);
                        double hei = Double.parseDouble(h);
                        double volume = len * wid * hei;
                        result.setText("Volume of Cuboid: " + String.format("%.2f", volume));
                    } catch (NumberFormatException e) {
                        result.setText("Invalid input.");
                    }
                } else {
                    result.setText("Enter all dimensions.");
                }
            }
        });
    }
}
