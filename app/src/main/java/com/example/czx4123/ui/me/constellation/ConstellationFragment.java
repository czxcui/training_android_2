package com.example.czx4123.ui.me.constellation;

import android.graphics.Paint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.NumberPicker;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;

import com.example.czx4123.base.BaseFragment2;
import com.example.czx4123.R;
import com.example.czx4123.bean.User;
import com.example.czx4123.utils.ConstellationUtils;

import cn.bmob.v3.BmobUser;
import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.UpdateListener;

public class ConstellationFragment extends BaseFragment2 {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root=inflater.inflate(R.layout.fragment_constellation,container,false);

        DatePicker datePicker=root.findViewById(R.id.datePicker);
        //将月份修改为中文
        localizeDatePickerMonth(datePicker);

        Button btnCheck=root.findViewById(R.id.btn_check);
        CardView cvResult=root.findViewById(R.id.cv_result);
        TextView tvIcon=root.findViewById(R.id.tv_icon);
        TextView tvName=root.findViewById(R.id.tv_name);
        TextView tvFortune=root.findViewById(R.id.tv_fortune);

        // 隐藏“日”，星座主要看月日（可选，DatePicker通常很难隐藏单个字段，这里忽略，只取值）
        // 这一步设置最大日期为今天，防止选到未来
        datePicker.setMaxDate(System.currentTimeMillis());
        btnCheck.setOnClickListener(v->{
            // 获取用户选择的的月和日
            // 注意：DatePicker 的 month 是从 0 开始的 (0=Jan, 11=Dec)
            int month=datePicker.getMonth()+1;
            int day=datePicker.getDayOfMonth();

            String name= ConstellationUtils.getName(month,day);
            String icon= ConstellationUtils.getIcon(month,day);
            String fortune= ConstellationUtils.getFortune(name);

            //展示UI
            tvIcon.setText(icon);
            tvName.setText(name);
            tvFortune.setText("今日运势："+fortune);

            cvResult.setVisibility(View.VISIBLE);

            //更新个人信息星座
            updateUserConstellation(name);

            Toast.makeText(getContext(),"你是尊贵的 "+name+"!",Toast.LENGTH_SHORT).show();

        });


        return root;
    }

    private void updateUserConstellation(String constellation) {
        if(BmobUser.isLogin()){
            User user=BmobUser.getCurrentUser(User.class);
            user.setConstellation(constellation);
            user.update(new UpdateListener() {
                @Override
                public void done(BmobException e) {
                    if(e==null){
                        Toast.makeText(getContext(),"星座已更新",Toast.LENGTH_SHORT).show();
                    }else{
                        Toast.makeText(getContext(),"同步失败："+e.getMessage(),Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }

    }

    /**
     * 通过寻找 DatePicker 内部的 NumberPicker 来修改月份显示
     */
    private void localizeDatePickerMonth(DatePicker datePicker){
        // 中文月份数组
        String[] months = {"一月", "二月", "三月", "四月", "五月", "六月",
                "七月", "八月", "九月", "十月", "十一月", "十二月"};

        // DatePicker 内部通常包含三个 NumberPicker（年、月、日）
        // 我们需要找到代表"月"的那个 NumberPicker 并设置 displayedValues

        // 这种方法需要通过 ID 查找，不同 Android 版本 ID 可能不同
        // 这里尝试一种比较通用的深层遍历查找方法
        finAndSetMonthPicker(datePicker,months);
    }

    private void finAndSetMonthPicker(ViewGroup viewGroup, String[] displayedValues) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View child=viewGroup.getChildAt(i);
            if(child instanceof NumberPicker){
                NumberPicker picker=(NumberPicker) child;
                // 只有月份的范围是 0-11，利用这个特征来识别月份滚轮
                if(picker.getMaxValue()==11&&picker.getMinValue()==0){
                    picker.setDisplayedValues(displayedValues);
                    return;// 找到了就结束
                }

            }else if(child instanceof  ViewGroup){
                // 如果是容器，继续递归查找
                finAndSetMonthPicker((ViewGroup) child,displayedValues);
            }
        }
    }
}
