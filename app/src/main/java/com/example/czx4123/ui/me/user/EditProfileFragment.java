package com.example.czx4123.ui.me.user;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.Navigation;

import com.example.czx4123.R;
import com.example.czx4123.base.BaseFragment2;
import com.example.czx4123.bean.User;

import cn.bmob.v3.BmobUser;
import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.UpdateListener;

public class EditProfileFragment extends BaseFragment2 {
    private String editType;
    private EditText etContent;
    private RadioGroup rgGender;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root=inflater.inflate(R.layout.fragment_edit_profile,container,false);

        TextView tvTitle=root.findViewById(R.id.tv_title);
        etContent=root.findViewById(R.id.et_content);
        rgGender=root.findViewById(R.id.rg_gender);
        Button btnSave=root.findViewById(R.id.btn_save);

        // 1. 获取传递过来的参数
        if(getArguments()!=null){
            editType=getArguments().getString("type");
            String currentValue=getArguments().getString("value");
            initView(tvTitle,currentValue);
        }

        btnSave.setOnClickListener(v->saveUserLoop());

        return root;
    }

    private void saveUserLoop() {
        if(!BmobUser.isLogin())return;
        User user=BmobUser.getCurrentUser(User.class);
        String newValue="";

        if("gender".equalsIgnoreCase(editType)){
            int checkedId=rgGender.getCheckedRadioButtonId();
            newValue=(checkedId==R.id.rb_male)?"男":"女";
        }else{
            newValue=etContent.getText().toString().trim();
            if(TextUtils.isEmpty(newValue)){
                Toast.makeText(getContext(),"内容不能为空",Toast.LENGTH_SHORT).show();
                return;
            }
        }

        // 设置User对象对应字段
        switch (editType){
            case "nickname":user.setNickName(newValue);break;
            case "gender":user.setSex("女".equals(newValue)?false:true);break;
            case "email":user.setEmail(newValue);break;
            case "signature":user.setInfo(newValue);break;
        }

        user.update(new UpdateListener() {
            @Override
            public void done(BmobException e) {
                if(e==null){
                    Toast.makeText(getContext(),"更新成功",Toast.LENGTH_SHORT).show();
                    Navigation.findNavController(getView()).navigateUp();

                }else{
                    Toast.makeText(getContext(),"更新失败："+e.getMessage(),Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void initView(TextView tvTitle, String currentValue) {
        if("gender".equalsIgnoreCase(editType)){
            etContent.setVisibility(View.GONE);
            rgGender.setVisibility(View.VISIBLE);
            tvTitle.setText("修改性别");
            if("女".equals(currentValue)){
                ((RadioButton)rgGender.findViewById(R.id.rb_femable)).setChecked(true);
            }else{
                ((RadioButton)rgGender.findViewById(R.id.rb_male)).setChecked(true);
            }
        }else{
            etContent.setVisibility(View.VISIBLE);
            rgGender.setVisibility(View.GONE);
            etContent.setText(currentValue);
            switch (editType){
                case "nickname":tvTitle.setText("修改昵称");break;
                case "email":tvTitle.setText("修改邮箱");break;
                case "signature":tvTitle.setText("修改个性签名");break;
            }

        }



    }
}
