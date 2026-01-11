package com.example.czx4123.ui.chart.candle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.github.mikephil.charting.data.CandleEntry;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CandleViewModel extends ViewModel {

    private final MutableLiveData<List<CandleEntry>> entries=new MutableLiveData<>();
    public final MutableLiveData<List<String>> weeks=new MutableLiveData<>();


    public CandleViewModel(){
        Random r=new Random(20260111);

        List<String> w=new ArrayList<>();
        List<CandleEntry> e=new ArrayList<>();

        float base=4.2f;// 假设 App 评分基准 4.2

        for (int i = 0; i < 10; i++) {
            w.add("W"+(i+1));

            float open=base+(r.nextFloat()-0.5f)*0.2f;
            float close=base+(r.nextFloat()-0.5f)*0.2f;
            float high=Math.max(open,close)+r.nextFloat()*0.2f;
            float low=Math.min(open,close)-r.nextFloat()*0.2f;

            e.add(new CandleEntry(i,high,low,open,close));

            base=(open+close)/2f;// 下周基准略延续
        }

        weeks.setValue(w);
        entries.setValue(e);
    }
    public LiveData<List<String>> getWeeks() { return weeks; }
    public LiveData<List<CandleEntry>> getEntries() { return entries; }
}
