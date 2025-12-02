package com.example.lab1_tunas;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class M002ActProfile extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.m002_act_profile);

        // Ẩn ActionBar nếu có
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
    }
}
