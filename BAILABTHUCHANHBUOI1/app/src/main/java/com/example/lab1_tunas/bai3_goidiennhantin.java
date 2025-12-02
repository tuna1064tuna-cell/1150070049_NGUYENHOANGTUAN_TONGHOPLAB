package com.example.lab1_tunas;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.widget.*;

public class bai3_goidiennhantin extends AppCompatActivity {

    EditText edtPhone, edtMessage;
    Button btnCall, btnSendSMS, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai3_goidiennhantin);

        // Ánh xạ ID
        edtPhone = findViewById(R.id.edtPhone);
        edtMessage = findViewById(R.id.edtMessage);
        btnCall = findViewById(R.id.btnCall);
        btnSendSMS = findViewById(R.id.btnSendSMS);
        btnBack = findViewById(R.id.btnBack);

        // Xử lý gọi điện
        btnCall.setOnClickListener(v -> {
            String phone = edtPhone.getText().toString();
            if (phone.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập số điện thoại!", Toast.LENGTH_SHORT).show();
            } else {
                // Mở ứng dụng gọi điện (ACTION_DIAL)
                Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phone));
                startActivity(intent);
            }
        });

        // Xử lý gửi tin nhắn
        btnSendSMS.setOnClickListener(v -> {
            String phone = edtPhone.getText().toString();
            String message = edtMessage.getText().toString();
            if (phone.isEmpty() || message.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập số và nội dung tin nhắn!", Toast.LENGTH_SHORT).show();
            } else {
                // Mở ứng dụng SMS
                Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:" + phone));
                intent.putExtra("sms_body", message);
                startActivity(intent);
            }
        });

        // Nút quay lại Bài 1
        btnBack.setOnClickListener(v -> finish());
    }
}
