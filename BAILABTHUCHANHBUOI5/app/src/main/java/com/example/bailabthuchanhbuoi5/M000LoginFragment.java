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

public class M000LoginFragment extends Fragment implements View.OnClickListener {

    private EditText edtEmail, edtPass;
    private Context mContext;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.m000_frg_login, container, false);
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
        v.findViewById(R.id.tv_login).setOnClickListener(this);
        v.findViewById(R.id.tv_register).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        // dùng anim hệ thống cho chắc, khỏi lỗi private anim
        v.startAnimation(AnimationUtils.loadAnimation(mContext, android.R.anim.fade_in));

        if (v.getId() == R.id.tv_login) {
            login(edtEmail.getText().toString().trim(), edtPass.getText().toString().trim());
        } else if (v.getId() == R.id.tv_register) {
            gotoRegisterScreen();
        }
    }

    private void gotoRegisterScreen() {
        ((MainActivity) mContext).gotoRegisterScreen();
    }

    private void login(String mail, String pass) {
        // validate rỗng giống lab
        if (mail.isEmpty() || pass.isEmpty()) {
            Toast.makeText(mContext, "Empty value", Toast.LENGTH_SHORT).show();
            return;
        }

        // Tạo request gọi API login
        AuthApi api = ApiClient.getClient().create(AuthApi.class);
        ApiModels.AuthRequest req = new ApiModels.AuthRequest(mail, pass);

        api.login(req).enqueue(new Callback<ApiModels.ApiResponse>() {
            @Override
            public void onResponse(Call<ApiModels.ApiResponse> call, Response<ApiModels.ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    // Trường hợp 200 OK -> backend trả message:
                    // "Login account successfully!"
                    Toast.makeText(mContext, response.body().message, Toast.LENGTH_SHORT).show();

                    // TODO: nếu cần thì chuyển sang màn hình chính ở đây
                    // ((MainActivity) mContext).gotoHomeScreen();
                } else {
                    // Không thành công: có thể là 404 (email không tồn tại), 401 (sai pass), 400 ...
                    int code = response.code();
                    String msg;
                    if (code == 404) {
                        msg = "Email is not existed!";
                    } else if (code == 401) {
                        msg = "Password is not correct!";
                    } else if (code == 400) {
                        msg = "Empty value";
                    } else {
                        msg = "Login fail: " + code;
                    }
                    Toast.makeText(mContext, msg, Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiModels.ApiResponse> call, Throwable t) {
                // Lỗi mạng / không gọi được API
                Toast.makeText(mContext, "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
