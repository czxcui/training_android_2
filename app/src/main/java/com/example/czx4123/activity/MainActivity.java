package com.example.czx4123.activity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.Toast;

import com.example.czx4123.R;
import com.example.czx4123.base.OnFragmentKeyDownListener;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;


import com.example.czx4123.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private NavController navController ;
    private AppBarConfiguration appBarConfiguration ;
    private List<OnFragmentKeyDownListener> onFragmentKeyDownListenerList=new ArrayList<>();
    private long exitTime;

    public void setOnFragmentKeyDownListener(OnFragmentKeyDownListener downListener){
        onFragmentKeyDownListenerList.add(downListener);
    }

    @RequiresApi(api = Build.VERSION_CODES.R)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        // 不做沉浸式，避免状态栏异常
//        WindowCompat.setDecorFitsSystemWindows(getWindow(), true);

        // 状态栏背景色
//        getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.purple_700));

        // 状态栏图标颜色：false=白色图标（适合深色背景）
        WindowInsetsControllerCompat controller =
                new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        controller.setAppearanceLightStatusBars(true);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        BottomNavigationView navView = findViewById(R.id.nav_view);
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.88
        appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.navigation_home, R.id.navigation_chart, R.id.navigation_video,R.id.navigation_me)
                .build();
        navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_main);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(binding.navView, navController);
    }

    @Override
    public boolean onSupportNavigateUp() {
        if(onFragmentKeyDownListenerList.size()!=0){
            onFragmentKeyDownListenerList.remove(onFragmentKeyDownListenerList.size()-1);
        }
        return NavigationUI.navigateUp(navController,appBarConfiguration);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (event.getAction() == KeyEvent.ACTION_DOWN && keyCode == KeyEvent.KEYCODE_BACK) {
            if (onFragmentKeyDownListenerList.size() != 0) {
                if (onFragmentKeyDownListenerList.get(onFragmentKeyDownListenerList.size() - 1)
                        .onKeyDown(keyCode, event)) {
                    Log.i("back:","1"+" "+onFragmentKeyDownListenerList);
                    return true;
                } else {
                    Log.i("back:","2"+" "+onFragmentKeyDownListenerList);
                    onSupportNavigateUp();
                }
            } else if (System.currentTimeMillis() - exitTime > 2000) {
                Log.i("back:",""+System.currentTimeMillis()+" "+exitTime);
                Toast.makeText(this, "再次按返回键退出", Toast.LENGTH_SHORT).show();
                exitTime = System.currentTimeMillis();
            } else {
                //假退出，返回桌面
                Intent intent = new Intent(Intent.ACTION_MAIN);
                intent.addCategory(Intent.CATEGORY_HOME);
                startActivity(intent);
                Log.i("back:","3");
                //finish(); //真退出
            }
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }
}