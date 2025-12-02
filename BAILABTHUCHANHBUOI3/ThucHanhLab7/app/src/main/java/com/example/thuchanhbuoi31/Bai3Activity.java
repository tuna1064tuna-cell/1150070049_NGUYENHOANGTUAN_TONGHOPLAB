package com.example.thuchanhbuoi31;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;

public class Bai3Activity extends AppCompatActivity {

    SeekBar seekR, seekG, seekB;
    TextView txtR, txtG, txtB;
    View viewRGB, viewCMY;

    int red = 0, green = 0, blue = 0;  //  FIX tên biến

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai3);

        seekR = findViewById(R.id.seekR);
        seekG = findViewById(R.id.seekG);
        seekB = findViewById(R.id.seekB);

        txtR = findViewById(R.id.txtR);
        txtG = findViewById(R.id.txtG);
        txtB = findViewById(R.id.txtB);

        viewRGB = findViewById(R.id.viewRGB);
        viewCMY = findViewById(R.id.viewCMY);

        // SET LISTENER
        seekR.setOnSeekBarChangeListener(listener);
        seekG.setOnSeekBarChangeListener(listener);
        seekB.setOnSeekBarChangeListener(listener);
    }

    // ---------------- LISTENER --------------- //
    SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
        @Override
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

            if (seekBar == seekR) red = progress;
            if (seekBar == seekG) green = progress;
            if (seekBar == seekB) blue = progress;

            txtR.setText("R = " + red);
            txtG.setText("G = " + green);
            txtB.setText("B = " + blue);

            // RGB
            viewRGB.setBackgroundColor(Color.rgb(red, green, blue));

            // CMY = màu bù của RGB
            int C = 255 - red;
            int M = 255 - green;
            int Y = 255 - blue;

            viewCMY.setBackgroundColor(Color.rgb(C, M, Y));
        }

        @Override
        public void onStartTrackingTouch(SeekBar seekBar) {}

        @Override
        public void onStopTrackingTouch(SeekBar seekBar) {}
    };
}
