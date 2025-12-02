package com.example.lab1_tunas;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.graphics.Color;
import android.widget.LinearLayout;
import java.util.Random;

public class M000ActSplash extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.m000_act_splash);

        // Ánh xạ view
        LinearLayout layoutSplash = findViewById(R.id.layoutSplash);
        ImageView imgAnimal = findViewById(R.id.imgAnimal);
        TextView tvName = findViewById(R.id.tvAnimalName);

        // Danh sách ảnh động vật trong drawable
        int[] animalImages = {
                R.drawable.cat,
                R.drawable.dog,
                R.drawable.fish,
                R.drawable.lion
        };

        // Danh sách tên tương ứng
        String[] animalNames = {
                "Con Mèo",
                "Con Chó",
                "Con Cá",
                "Con Sư tử"
        };

        // Danh sách màu nền
        int[] colors = {
                Color.parseColor("#FFCDD2"), // đỏ nhạt
                Color.parseColor("#C8E6C9"), // xanh lá nhạt
                Color.parseColor("#BBDEFB"), // xanh dương nhạt
                Color.parseColor("#FFF9C4")  // vàng nhạt
        };

        // Random ngẫu nhiên 1 con vật
        Random random = new Random();
        int index = random.nextInt(animalImages.length);

        // Gán hình, tên, và màu nền tương ứng
        imgAnimal.setImageResource(animalImages[index]);
        tvName.setText(animalNames[index]);
        layoutSplash.setBackgroundColor(colors[index]);
    }
}
