package com.example.bailabthuchanhbuoi5;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class M001RegisterFragment extends Fragment implements View.OnClickListener {

    private EditText edtEmail, edtPass, edtRepass;
    private Context mContext;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.m001_frg_register, container, false);
        initView(rootView);
        return rootView;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        mContext = context;
    }

    private void initView(View v) {
        edtEmail = v.findViewById(R.id.edt_email);
        edtPass = v.findViewById(R.id.edt_pass);
        edtRepass = v.findViewById(R.id.edt_re_pass);
        v.findViewById(R.id.tv_register).setOnClickListener(this);
        v.findViewById(R.id.iv_back).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        // dùng anim hệ thống cho chắc, tránh lỗi private anim
        v.startAnimation(AnimationUtils.loadAnimation(mContext, android.R.anim.fade_in));

        if (v.getId() == R.id.iv_back) {
            gotoLoginScreen();
        } else if (v.getId() == R.id.tv_register) {
            register(
                    edtEmail.getText().toString().trim(),
                    edtPass.getText().toString().trim(),
                    edtRepass.getText().toString().trim()
            );
        }
    }

    private void gotoLoginScreen() {
        ((MainActivity) mContext).gotoLoginScreen();
    }

    private void register(String mail, String pass, String repass) {
        // validate rỗng giống yêu cầu lab
        if (mail.isEmpty() || pass.isEmpty() || repass.isEmpty()) {
            Toast.makeText(mContext, "Empty value", Toast.LENGTH_SHORT).show();
            return;
        }

        // kiểm tra nhập lại mật khẩu
        if (!pass.equals(repass)) {
            Toast.makeText(mContext, "Password is not match", Toast.LENGTH_SHORT).show();
            return;
        }

        // gọi API register
        AuthApi api = ApiClient.getClient().create(AuthApi.class);
        ApiModels.AuthRequest req = new ApiModels.AuthRequest(mail, pass);

        api.register(req).enqueue(new Callback<ApiModels.ApiResponse>() {
            @Override
            public void onResponse(Call<ApiModels.ApiResponse> call,
                                   Response<ApiModels.ApiResponse> response) {

                if (response.isSuccessful() && response.body() != null) {
                    // 200 OK -> backend trả message: "Register account successfully!"
                    Toast.makeText(mContext, response.body().message, Toast.LENGTH_SHORT).show();
                    // sau khi đăng ký xong quay về màn Login
                    gotoLoginScreen();
                } else {
                    // map status code sang message giống logic cũ
                    int code = response.code();
                    String msg;
                    if (code == 409) {          // Conflict: email tồn tại
                        msg = "Email is existed!";
                    } else if (code == 400) {   // BadRequest: Empty value (trường hợp backend kiểm tra lại)
                        msg = "Empty value";
                    } else {
                        msg = "Register fail: " + code;
                    }
                    Toast.makeText(mContext, msg, Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiModels.ApiResponse> call, Throwable t) {
                Toast.makeText(mContext, "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
