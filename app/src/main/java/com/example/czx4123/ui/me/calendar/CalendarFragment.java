package com.example.czx4123.ui.me.calendar;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.czx4123.R;
import com.example.czx4123.base.BaseFragment2;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.prolificinteractive.materialcalendarview.MaterialCalendarView;
import com.prolificinteractive.materialcalendarview.format.ArrayWeekDayFormatter;
import com.prolificinteractive.materialcalendarview.format.TitleFormatter;

import org.threeten.bp.DayOfWeek;
import org.w3c.dom.Text;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class CalendarFragment extends BaseFragment2 {
    private EditText etTodo;
    private TextView tvSelectedDate;
    private String currentSelectedDateKey; // 用于存储当前选中的日期字符串，作为存储的Key
    private SharedPreferences sharedPreferences;
    private MaterialCalendarView calendarView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root=inflater.inflate(R.layout.fragment_calendar,container,false);

        calendarView=root.findViewById(R.id.calendarView);
        tvSelectedDate=root.findViewById(R.id.tv_selected_date);
        etTodo=root.findViewById(R.id.et_todo);
        Button btnSave=root.findViewById(R.id.btn_save);

        setCalendarChineseStyle();

        //初始化存储
        sharedPreferences= requireActivity().getSharedPreferences("CalendarNotes", Context.MODE_PRIVATE);

        //获取当前系统精准时间戳
        CalendarDay today = CalendarDay.today();
        calendarView.setDateSelected(today,true);

        //初始化Key和UI
        currentSelectedDateKey=formatDateKey(today);
        updateDateLabel(today);
        loadNoteForDate(currentSelectedDateKey);

        //刷新高亮圆点（检查所有已有记录的日期）
        refreshCalendarDots();

        calendarView.setOnDateChangedListener((widget, date, selected) -> {
            currentSelectedDateKey=formatDateKey(date);
            updateDateLabel(date);
            loadNoteForDate(currentSelectedDateKey);
        });



        btnSave.setOnClickListener(v->{
            String note =etTodo.getText().toString();
            saveNoteForDate(currentSelectedDateKey,note);
            Toast.makeText(getContext(),"已保存："+currentSelectedDateKey+" 的记录",Toast.LENGTH_SHORT);
            // 保存后，立即刷新日历上的圆点
            refreshCalendarDots();
        });


        return root;
    }
    // 读取所有 SharedPreferences 中的 Key，如果有内容，则添加到高亮列表
    private void refreshCalendarDots() {
        List<CalendarDay> dateWithNotes=new ArrayList<>();
        Map<String,?> allEntries=sharedPreferences.getAll();

        for (Map.Entry<String, ?> entry : allEntries.entrySet()) {
            String note=(String) entry.getValue();
            // 只有当内容不为空时，才高亮
            if(!TextUtils.isEmpty(note)){
                try {
                    // 解析 Key (yyyy-MM-dd) 回 CalendarDay
                    String[] parts=entry.getKey().split("-");
                    if(parts.length==3){
                        int year=Integer.parseInt(parts[0]);
                        int month=Integer.parseInt(parts[1]);
                        int day=Integer.parseInt(parts[2]);
                        dateWithNotes.add(CalendarDay.from(year,month,day));
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    // 移除旧的装饰器，添加新的
        calendarView.removeDecorators();
        // 添加红色圆点装饰器
        calendarView.addDecorator(new EventDecorator(Color.RED,dateWithNotes));
    }

    /**
     * 专门用于设置中文样式和周一开头
     */
    private void setCalendarChineseStyle(){
        // 1. 设置周一为每周的第一天
        calendarView.state().edit()
                .setFirstDayOfWeek(DayOfWeek.of(Calendar.MONDAY))
                .commit();

        // 2. 设置顶部月份标题格式 (例如：2026年1月)
        calendarView.setTitleFormatter(new TitleFormatter() {
            @Override
            public CharSequence format(CalendarDay day) {
                return day.getYear()+"年"+ day.getMonth()+"月";
            }
        });
        // 3. 设置星期的中文显示 (周日, 周一...)
        // 注意：MaterialCalendarView 默认数组顺序是从周日开始
        String[] cnWeekDays={"日","一", "二", "三", "四", "五", "六"};
        calendarView.setWeekDayFormatter(new ArrayWeekDayFormatter(cnWeekDays));

    }

    private void updateDateLabel(CalendarDay date) {
        String label=String.format(Locale.CHINA,"%d年%d月%d日",date.getYear(),date.getMonth(),date.getDay());
        tvSelectedDate.setText("当前选择："+label);
    }

    // 辅助方法：生成 Key 格式 yyyy-MM-dd
    private String formatDateKey(CalendarDay date) {
        return String.format(Locale.getDefault(),"%d-%02d-%02d",date.getYear(),date.getMonth(),date.getDay());
    }



    // 从 SharedPreferences 读取数据
    private void loadNoteForDate(String dateKey){
        // 如果没有记录，默认为空字符串
        String savedNote = sharedPreferences.getString(dateKey, "");
        etTodo.setText(savedNote);
        // 将光标移到末尾
        etTodo.setSelection(savedNote.length());
    }
    // 保存数据到 SharedPreferences
    private void saveNoteForDate(String dateKey,String note){
        SharedPreferences.Editor editor=sharedPreferences.edit();
        if(TextUtils.isEmpty(note)){
            editor.remove(dateKey);// 如果内容清空了，就删除记录
        }else{
            editor.putString(dateKey,note);
        }

        editor.apply();// 使用 apply() 异步提交
    }
}
