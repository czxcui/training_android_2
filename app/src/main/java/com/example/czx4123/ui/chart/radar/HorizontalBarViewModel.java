package com.example.czx4123.ui.chart.radar;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.github.mikephil.charting.data.RadarEntry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class HorizontalBarViewModel extends ViewModel {
    private final MutableLiveData<List<String>> labels=new MutableLiveData<>();
    private final MutableLiveData<List<RadarEntry>> entries =new MutableLiveData<>();

    public  HorizontalBarViewModel (){
        List<String> dims = Arrays.asList("语法基础", "指针引用", "内存管理", "STL", "算法", "并发");
        labels.setValue(dims);
        Random r=new Random(20260110);
        List<RadarEntry> list=new ArrayList<>();
        for (int i = 0; i < dims.size(); i++) {
            list.add(new RadarEntry(65+r.nextInt(36)));
        }
        entries .setValue(list);
    }
    public LiveData<List<String>> getLabels() { return labels; }
    public LiveData<List<RadarEntry>> getEntries() {
        return entries;
    }
}
