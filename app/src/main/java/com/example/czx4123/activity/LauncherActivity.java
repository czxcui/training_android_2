package com.example.czx4123.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.example.czx4123.R;

public class LauncherActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                SharedPreferences sharedPreferences=getSharedPreferences("setting", MODE_PRIVATE);
                boolean isFirst = sharedPreferences.getBoolean("isFirst", true);
                if(isFirst){
                    sharedPreferences.edit().putBoolean("isFirst",false).apply();
                    Intent intent=new Intent(LauncherActivity.this,IntroActivity.class);
                    startActivity(intent);
                }else{
                    Intent intent=new Intent(LauncherActivity.this,SplashActivity.class);
                    startActivity(intent);
                }
                finish();
            }
        },1000);
        //预加载
        Glide.with(this).load("http://5b0988e595225.cdn.sohucs.com/images/" +
                "20190831/05de49d16e374e9e997bc97fdf29b0cc.gif").preload();
    }
}