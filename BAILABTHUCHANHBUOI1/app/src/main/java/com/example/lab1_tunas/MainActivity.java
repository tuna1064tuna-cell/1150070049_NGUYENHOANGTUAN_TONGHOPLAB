package com.example.lab1_tunas;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    EditText edtNumber1, edtNumber2;
    TextView tvResult;
    Button btnAdd, btnSub, btnMul, btnDiv, btnMod;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ ID và gắn sự kiện
        initControl();
    }

    private void initControl() {
        // ------------------------------
        // ÁNH XẠ GIAO DIỆN
        // ------------------------------
        edtNumber1 = findViewById(R.id.edtNumber1);
        edtNumber2 = findViewById(R.id.edtNumber2);
        tvResult   = findViewById(R.id.tvResult);

        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);
        btnDiv = findViewById(R.id.btnDiv);
        btnMod = findViewById(R.id.btnMod);

        // ------------------------------
        // XỬ LÝ PHÉP TOÁN
        // ------------------------------
        View.OnClickListener listener = v -> {
            String s1 = edtNumber1.getText().toString().trim();
            String s2 = edtNumber2.getText().toString().trim();

            if (s1.isEmpty() || s2.isEmpty()) {
                tvResult.setText("Vui lòng nhập đủ hai số!");
                return;
            }

            double num1 = Double.parseDouble(s1);
            double num2 = Double.parseDouble(s2);
            double result = 0;

            // ⚙️ Xử lý phép tính
            int id = v.getId();
            if (id == R.id.btnAdd) {
                result = num1 + num2;
            } else if (id == R.id.btnSub) {
                result = num1 - num2;
            } else if (id == R.id.btnMul) {
                result = num1 * num2;
            } else if (id == R.id.btnDiv) {
                if (num2 == 0) {
                    tvResult.setText("Không thể chia cho 0!");
                    return;
                }
                result = num1 / num2;
            } else if (id == R.id.btnMod) {
                if (num2 == 0) {
                    tvResult.setText("Không thể chia cho 0!");
                    return;
                }
                result = num1 % num2;
            }

            tvResult.setText("Kết quả: " + result);
        };

        // Gắn cùng 1 listener cho 5 nút
        btnAdd.setOnClickListener(listener);
        btnSub.setOnClickListener(listener);
        btnMul.setOnClickListener(listener);
        btnDiv.setOnClickListener(listener);
        btnMod.setOnClickListener(listener);

        // ------------------------------
        // NÚT MỞ BÀI 2 - XÚC XẮC
        // ------------------------------
        Button btnOpenRandom = findViewById(R.id.btnOpenRandom);
        btnOpenRandom.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, xucxaclab2.class);
            startActivity(intent);
        });

        // ------------------------------
        // NÚT MỞ BÀI 3 - GỌI ĐIỆN / NHẮN TIN
        // ------------------------------
        Button btnOpenCall = findViewById(R.id.btnOpenCall);
        btnOpenCall.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, bai3_goidiennhantin.class);
            startActivity(intent);
        });

        // ------------------------------
        // 🔹 CHUẨN BỊ SẴN CHO LAB 2
        // ------------------------------
        Button btnOpenLab2Splash  = findViewById(R.id.btnOpenLab2Splash);
        Button btnOpenLab2Loading = findViewById(R.id.btnOpenLab2Loading);
        Button btnOpenLab2Profile = findViewById(R.id.btnOpenLab2Profile);

        if (btnOpenLab2Splash != null)
            btnOpenLab2Splash.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, M000ActSplash.class);
                startActivity(intent);
            });

        if (btnOpenLab2Loading != null)
            btnOpenLab2Loading.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, M001ActLoading.class);
                startActivity(intent);
            });

        if (btnOpenLab2Profile != null)
            btnOpenLab2Profile.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, M002ActProfile.class);
                startActivity(intent);
            });
    }
}
