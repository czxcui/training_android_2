package com.example.czx4123.ui.chart.bubble;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.github.mikephil.charting.data.BubbleEntry;
import com.github.mikephil.charting.data.RadarEntry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class BubbleViewModel extends ViewModel {
    private final MutableLiveData<List<String>> labels=new MutableLiveData<>();
    private final MutableLiveData<List<BubbleEntry>> entries =new MutableLiveData<>();

    public BubbleViewModel(){
        // x：需求热度(0~100)   y：薪资(10~50k)   size：学习成本(越大越难)
        List<String> tech = Arrays.asList("React", "Vue", "Flutter", "RN", "SwiftUI", "KMP");
        labels.setValue(tech);
        Random r=new Random(20260112);
        List<BubbleEntry> list=new ArrayList<>();
        for (int i = 0; i < tech.size(); i++) {
            float demand=40+r.nextInt(61);
            float salary=10+r.nextInt(41);
            float diff=1+r.nextFloat()*4f;
            list.add(new BubbleEntry(i,salary,diff));
        }
        entries .setValue(list);
    }
    public LiveData<List<String>> getLabels() { return labels; }
    public LiveData<List<BubbleEntry>> getEntries() {
        return entries;
    }
}
