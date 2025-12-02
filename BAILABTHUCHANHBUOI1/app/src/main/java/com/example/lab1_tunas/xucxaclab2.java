package com.example.lab1_tunas;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import java.util.Random;

public class xucxaclab2 extends AppCompatActivity {

    TextView tvRandom;
    Button btnRandom, btnBack;
    ImageView imgDice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_xucxaclab2);

        tvRandom = findViewById(R.id.tvRandom);
        btnRandom = findViewById(R.id.btnRandom);
        btnBack = findViewById(R.id.btnBack);
        imgDice = findViewById(R.id.imgDice);

        Random random = new Random();

        // Khi nhấn nút, tạo số ngẫu nhiên từ 1 đến 6
        btnRandom.setOnClickListener(v -> {
            int number = random.nextInt(6) + 1;
            tvRandom.setText("Kết quả xúc xắc: " + number);

            // Nếu có hình xúc xắc, hiển thị theo số
            switch (number) {
                case 1: imgDice.setImageResource(R.drawable.dice_2); break;
                case 2: imgDice.setImageResource(R.drawable.dice_1); break;
                case 3: imgDice.setImageResource(R.drawable.dice_3); break;
                case 4: imgDice.setImageResource(R.drawable.dice_4); break;
                case 5: imgDice.setImageResource(R.drawable.dice_5); break;
                case 6: imgDice.setImageResource(R.drawable.dice_6); break;
            }
        });

        // Nút quay lại Bài 1
        btnBack.setOnClickListener(v -> finish());
    }
}
