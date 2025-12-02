package com.example.thuchanhbuoi3;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

public class LengthActivity extends AppCompatActivity {

    Spinner spFromLen, spToLen;
    EditText txtValue;
    TextView txtResultLen;

    // Danh sách đơn vị độ dài
    String[] units = {
            "mm", "cm", "m", "km", "inch", "foot", "yard"
    };

    // Ma trận tỷ lệ (CHUẨN)
    double[][] ratio = {
            {1,        0.1,      0.001,     0.000001,  0.03937, 0.00328, 0.00109},   // mm
            {10,       1,        0.01,      0.00001,   0.3937,  0.0328,  0.0109 },   // cm
            {1000,     100,      1,         0.001,     39.37,   3.2808,  1.0936},    // m
            {1000000,  100000,   1000,      1,         39370,   3280.8,  1093.6},    // km
            {25.4,     2.54,     0.0254,    0.0000254, 1,       0.0833,  0.0277},    // inch
            {304.8,    30.48,    0.3048,    0.0003048, 12,      1,       0.3333},    // foot
            {914.4,    91.44,    0.9144,    0.0009144, 36,      3,       1}          // yard
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_length);

        spFromLen = findViewById(R.id.spFromLen);
        spToLen = findViewById(R.id.spToLen);
        txtValue = findViewById(R.id.txtValue);
        txtResultLen = findViewById(R.id.txtResultLen);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                units
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spFromLen.setAdapter(adapter);
        spToLen.setAdapter(adapter);

        Button btn = findViewById(R.id.btnConvertLen);
        btn.setOnClickListener(v -> convertLength());
    }

    private void convertLength() {
        try {
            double value = Double.parseDouble(txtValue.getText().toString());
            int from = spFromLen.getSelectedItemPosition();
            int to = spToLen.getSelectedItemPosition();

            double result = value * ratio[from][to];
            txtResultLen.setText("Kết quả: " + result);
        }
        catch (Exception e) {
            txtResultLen.setText("Lỗi: hãy nhập số!");
        }
    }
}
