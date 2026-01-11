package com.example.czx4123.utils;

import android.content.Context;
import android.widget.Toast;

import androidx.navigation.NavController;

import cn.bmob.v3.BmobUser;
import com.example.czx4123.R;
public class AuthGuard {


    public static void check(Context context, NavController navController,Runnable action){
        if(BmobUser.isLogin()){
            // 已登录，执行原本想要的操作
            action.run();
        }else{
            // 未登录，提示并跳转到登录页
            Toast.makeText(context, "请先登录", Toast.LENGTH_SHORT).show();
            // 假设你的登录页在 navigation 中的 id 是 loginFragment
            // 请确保你的 nav_graph 中有这个全局 action 或直接跳转 ID
            // 这里为了通用，通常建议在 mobile_navigation.xml 添加一个全局 action 指向 loginFragment
            // 或者直接 navigate(R.id.loginFragment)
            try {
                navController.navigate(R.id.loginFragment);

            }catch (Exception e){
                // 如果当前页面可以直接跳 loginFragment
                e.printStackTrace();
            }

        }
    }
}
