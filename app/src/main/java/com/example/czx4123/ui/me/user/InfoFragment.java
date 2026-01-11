package com.example.czx4123.ui.me.user;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.example.czx4123.R;
import com.example.czx4123.base.BaseFragment2;
import com.example.czx4123.bean.User;
import com.google.android.material.snackbar.Snackbar;

import cn.bmob.v3.BmobUser;

public class InfoFragment extends BaseFragment2 {


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root = inflater.inflate(R.layout.fragment_info, container, false);
        TextView textView=root.findViewById(R.id.textView);
        TextView textView2=root.findViewById(R.id.textView2);
        TextView textView3=root.findViewById(R.id.textView3);
        TextView textView4=root.findViewById(R.id.textView4);
        TextView textView5=root.findViewById(R.id.textView5);
        TextView textView6=root.findViewById(R.id.textView6);
        TextView textView7=root.findViewById(R.id.textView7);

        if(BmobUser.isLogin()){
            User currentUser = BmobUser.getCurrentUser(User.class);
            textView.setText(currentUser.getUsername());
            textView3.setText(currentUser.getNickName());
            textView4.setText(currentUser.isSex()?"男":"女");
            textView5.setText(currentUser.getEmail());
            textView6.setText(currentUser.getInfo());
            textView7.setText(currentUser.getConstellation());
        }

        //点击跳转去修改星座
        textView7.setOnClickListener(v->{
            Navigation.findNavController(v).navigate(R.id.action_infoFragment_to_constellationFragment);
        });

        textView3.setOnClickListener(v->jumpToEdit(v,"nickname",textView3.getText().toString()));
        textView4.setOnClickListener(v->jumpToEdit(v,"gender",textView4.getText().toString()));
        textView5.setOnClickListener(v->jumpToEdit(v,"email",textView5.getText().toString()));
        textView6.setOnClickListener(v->jumpToEdit(v,"signature",textView6.getText().toString()));


        Button button=root.findViewById(R.id.button2);
        button.setOnClickListener(this::loginOut);

        return root;
    }

    private void jumpToEdit(View v, String type, String value) {
        Bundle bundle=new Bundle();
        bundle.putString("type",type);
        bundle.putString("value",value);
        Navigation.findNavController(v).navigate(R.id.editProfileFragment,bundle);
    }

    private void loginOut(View view) {
        BmobUser.logOut();
        Navigation.findNavController(view).navigateUp();
        Snackbar.make(view, "退出登录成功" , Snackbar.LENGTH_LONG).show();
    }
}