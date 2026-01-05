package com.ezpass.expressway.helper;

import androidx.appcompat.app.AppCompatActivity;

import com.ezpass.expressway.api.model.response.UserResponse;

public class Constant {

    public static UserResponse user;

    public static UserResponse getUser() {
        if (user == null){
            return new UserResponse();
        }
        return user;
    }

    public static void setUser(UserResponse user) {
        Constant.user = user;
    }

    public Boolean isLoggedIn()  {
        String token = new SharedPreferenceUtil().getFromSp(Constants.SharedPreferenceKey.token, AppCompatActivity.MODE_PRIVATE);
        if (token != null) {
            return !token.isEmpty();
        }
        return false;
    }
}

