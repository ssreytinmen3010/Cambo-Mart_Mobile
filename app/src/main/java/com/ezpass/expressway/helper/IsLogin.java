package com.ezpass.expressway.helper;

import androidx.appcompat.app.AppCompatActivity;

public class IsLogin {
    public Boolean isLoggedIn()  {
        String token = new SharedPreferenceUtil().getFromSp(Constants.SharedPreferenceKey.token, AppCompatActivity.MODE_PRIVATE);
        if (token != null) {
            return !token.isEmpty();
        }
        return false;
    }
}
