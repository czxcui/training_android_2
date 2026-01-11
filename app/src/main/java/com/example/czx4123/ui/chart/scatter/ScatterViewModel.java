package com.example.czx4123.ui.chart.scatter;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.github.mikephil.charting.data.BubbleEntry;
import com.github.mikephil.charting.data.Entry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class ScatterViewModel extends ViewModel {

    private final MutableLiveData<List<Entry>> entries =new MutableLiveData<>();

    public ScatterViewModel(){
        // x: 投放金额(千元)  y: 转化数(单)
        Random r=new Random(20260114);
        List<Entry> list=new ArrayList<>();
        for (int i = 0; i < 30; i++) {
            float spend=5+r.nextInt(96);
            // 模拟“投放越多一般转化越高”，但有噪声
            float conv=spend*(1.2f+r.nextFloat())+(r.nextFloat()-0.5f)*20f;
            list.add(new Entry(spend,Math.max(0f,conv)));
        }

        Collections.sort(list, new Comparator<Entry>() {
            @Override
            public int compare(Entry entry, Entry t1) {
                return Float.compare(entry.getX(),t1.getX());
            }
        });

        entries .setValue(list);
    }

    public LiveData<List<Entry>> getEntries() {
        return entries;
    }
}
