package com.example.lab1_tunas;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ProgressBar;
import android.widget.TextView;

public class M001ActLoading extends AppCompatActivity {

    ProgressBar progressBar;
    TextView tvPercent;
    int progress = 0;
    Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.m001_act_loading);

        progressBar = findViewById(R.id.progressBar);
        tvPercent = findViewById(R.id.tvPercent);

        // Gọi hàm chạy tiến trình
        startLoading();
    }

    private void startLoading() {
        // Runnable lặp lại mỗi 50ms
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                progress += 2; // tăng dần 2%
                progressBar.setProgress(progress);
                tvPercent.setText(progress + " %");

                if (progress < 100) {
                    handler.postDelayed(this, 50); // tiếp tục chạy
                } else {
                    // Khi xong thì chuyển sang màn hình profile
                    Intent intent = new Intent(M001ActLoading.this, M002ActProfile.class);
                    startActivity(intent);
                    finish();
                }
            }
        }, 100);
    }
}
