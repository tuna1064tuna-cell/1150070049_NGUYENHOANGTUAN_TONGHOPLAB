package com.example.thuchanhbuoi3;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    Spinner spFrom, spTo;
    EditText txtAmount;
    TextView txtResult;

    // Danh sách tiền
    String[] currencyNames = {
            "USD", "EUR", "GBP", "AUD", "CAD", "ZAR", "NZD", "VND", "INR", "JPY"
    };

    // Ma trận tỉ giá (ví dụ)
    double[][] rate = {
            //USD,  EUR,  GBP,  AUD,  CAD,  ZAR,  NZD,  VND,      INR,    JPY
            {1   , 0.91, 0.78, 1.48, 1.36, 18.2 , 1.64 , 24000 ,   83   , 151},
            {1.10, 1   , 0.86, 1.63, 1.49, 20.0 , 1.80 , 26500 ,   92   , 166},
            {1.28, 1.16, 1   , 1.90, 1.71, 23.0 , 2.07 , 30000 ,   105  , 188},
            {0.67, 0.61, 0.53, 1   , 0.90, 12.0 , 1.09 , 15800 ,   55   , 97 },
            {0.74, 0.67, 0.59, 1.11, 1   , 13.3 , 1.21 , 17600 ,   62   , 110},
            {0.055,0.050,0.043,0.083,0.075,1   , 0.091, 1300  ,   4.7  , 8.3},
            {0.61, 0.55, 0.48, 0.92, 0.83, 11.0 , 1    , 14500 ,   51   , 90 },
            {0.000042,0.000038,0.000033,0.000063,0.000057,0.00077,0.000069,1,0.0035,0.0062},
            {0.012,0.011,0.0095,0.018,0.016,0.21,0.0196,285,1,1.78},
            {0.0066,0.0060,0.0053,0.010,0.0091,0.12,0.011,160,0.56,1}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spFrom = findViewById(R.id.spFrom);
        spTo = findViewById(R.id.spTo);
        txtAmount = findViewById(R.id.txtAmount);
        txtResult = findViewById(R.id.txtResult);

        // Đổ dữ liệu vào Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                currencyNames
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spFrom.setAdapter(adapter);
        spTo.setAdapter(adapter);

        // Nút đổi tiền
        Button btn = findViewById(R.id.btnConvert);
        btn.setOnClickListener(v -> convertMoney());

        // ⭐ NÚT CHUYỂN SANG BÀI 2
        Button btnGoLength = findViewById(R.id.btnGoLength);
        btnGoLength.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LengthActivity.class);
            startActivity(intent);
        });
    }

    private void convertMoney() {
        try {
            double amount = Double.parseDouble(txtAmount.getText().toString());
            int from = spFrom.getSelectedItemPosition();
            int to = spTo.getSelectedItemPosition();

            double result = amount * rate[from][to];
            txtResult.setText("Kết quả: " + result);
        }
        catch (Exception e) {
            txtResult.setText("Lỗi: hãy nhập số tiền!");
        }
    }
}
