package com.example.thuchanhbuoi2;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.Locale;

public class LanguageActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_language);

        // 🔹 Gắn Toolbar làm ActionBar hiển thị menu
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // 🔹 Đặt tiêu đề cho Toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.app_name);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // 🔹 Nạp menu từ res/menu/menu_language.xml
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_language, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // 🔹 Xử lý khi người dùng chọn ngôn ngữ
        int id = item.getItemId();

        if (id == R.id.menu_english) {
            setLocale("en");
            return true;
        } else if (id == R.id.menu_vietnamese) {
            setLocale("vi");
            return true;
        } else if (id == R.id.menu_french) {
            setLocale("fr");
            return true;
        } else {
            return super.onOptionsItemSelected(item);
        }

    }

    private void setLocale(String langCode) {
        // 🔹 Tạo đối tượng Locale mới
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);

        // 🔹 Cập nhật cấu hình ngôn ngữ
        Configuration config = new Configuration();
        config.setLocale(locale);
        getResources().updateConfiguration(config, getResources().getDisplayMetrics());

        // 🔹 Làm mới Activity để áp dụng thay đổi
        Intent intent = getIntent();
        finish();
        startActivity(intent);
    }
}
