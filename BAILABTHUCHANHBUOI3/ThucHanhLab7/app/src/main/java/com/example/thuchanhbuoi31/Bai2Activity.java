package com.example.thuchanhbuoi31;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Bai2Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai2);

        // Ánh xạ các control
        CheckBox chkAgree = findViewById(R.id.chkAgree);
        EditText edt = findViewById(R.id.edtCustom);

        Button btnToast = findViewById(R.id.btnToast);
        Button btnDialog = findViewById(R.id.btnDialog);
        Button btnBack = findViewById(R.id.btnBack);
        Button btnGo3 = findViewById(R.id.btnGoBai3);   // NÚT SANG BÀI 3

        // Checkbox event
        chkAgree.setOnCheckedChangeListener((button, checked) -> {
            if (checked)
                showToast("Bạn đã đồng ý");
            else
                showToast("Bạn đã bỏ chọn");
        });

        // Button Toast
        btnToast.setOnClickListener(v -> {
            String msg = edt.getText().toString().trim();
            if (msg.isEmpty()) {
                showToast("Bạn chưa nhập nội dung!");
            } else {
                showToast(msg);
            }
        });

        // Dialog
        btnDialog.setOnClickListener(v -> showDialog());

        // Nút quay về
        btnBack.setOnClickListener(v -> finish());

        // ⭐ NÚT SANG BÀI 3
        btnGo3.setOnClickListener(v -> {
            Intent i = new Intent(Bai2Activity.this, Bai3Activity.class);
            startActivity(i);
        });
    }

    // ==========================
    // 🔵 CUSTOM TOAST
    // ==========================
    private void showToast(String msg) {
        LayoutInflater inflater = getLayoutInflater();
        View layout = inflater.inflate(R.layout.custom_toast, null);

        TextView txt = layout.findViewById(R.id.txtToastMsg);
        txt.setText(msg);

        Toast toast = new Toast(this);
        toast.setGravity(Gravity.CENTER, 0, 0);
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setView(layout);
        toast.show();
    }

    // ==========================
    // 🔵 CUSTOM DIALOG
    // ==========================
    private void showDialog() {
        String[] options = {"SELECT", "DELETE", "CANCEL"};

        new AlertDialog.Builder(this)
                .setTitle("Chọn hành động")
                .setItems(options, (dialog, which) -> {
                    showToast("Bạn chọn: " + options[which]);
                })
                .show();
    }
}
