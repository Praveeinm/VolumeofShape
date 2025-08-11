package com.example.volumeofshape;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ArrayList<modal> arrayList;

    GridView gridView;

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

        gridView = findViewById(R.id.gridview);
        arrayList = new ArrayList<>();

        modal s1 = new modal(R.drawable.cube,"Cube");
        modal s2 = new modal(R.drawable.cuboid,"Cuboid");
        modal s3 = new modal(R.drawable.cylinder,"Cylinder");
        modal s4 = new modal(R.drawable.sphere,"Sphere");

        arrayList.add(s1);
        arrayList.add(s2);
        arrayList.add(s3);
        arrayList.add(s4);

        customAdapter adapter = new customAdapter(getApplicationContext(),arrayList);
        gridView.setAdapter(adapter);
        gridView.setNumColumns(2);

        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                modal selectedShape = arrayList.get(position);
                Intent intent = null;

                switch (selectedShape.getShapename()) {
                    case "Cube":
                        intent = new Intent(MainActivity.this, Cube.class);
                        break;
                    case "Cuboid":
                        intent = new Intent(MainActivity.this, Cuboid.class);
                        break;
                    case "Cylinder":
                        intent = new Intent(MainActivity.this, Cylinder.class);
                        break;
                    case "Sphere":
                        intent = new Intent(MainActivity.this, sphere.class);
                        break;
                    default:
                        // Handle unknown shapes (optional)
                        break;
                }

                if (intent != null) {
                    startActivity(intent);
                }
            }
        });


    }
}