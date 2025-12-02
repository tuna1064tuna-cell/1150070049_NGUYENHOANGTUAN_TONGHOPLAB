package com.example.thuchanhbuoi31;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2 nút custom
        Button b1 = findViewById(R.id.btnCustom1);
        Button b2 = findViewById(R.id.btnCustom2);

        b1.setOnClickListener(v ->
                Toast.makeText(this, "Bạn đã nhấn Custom Button 1", Toast.LENGTH_SHORT).show()
        );

        b2.setOnClickListener(v ->
                Toast.makeText(this, "Bạn đã nhấn Custom Button 2", Toast.LENGTH_SHORT).show()
        );

        //  Nút sang bài 2
        Button btnGoBai2 = findViewById(R.id.btnGoBai2);
        btnGoBai2.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Bai2Activity.class);
            startActivity(intent);
        });
    }
}
