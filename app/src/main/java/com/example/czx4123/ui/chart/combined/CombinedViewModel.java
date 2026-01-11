package com.example.czx4123.ui.chart.combined;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CombinedViewModel extends ViewModel {
    public static  class CombinedPoint{
        public final String month;
        public final float studyHours;
        public final float projects;

        public CombinedPoint(String month, float studyHours, float projects) {
            this.month = month;
            this.studyHours = studyHours;
            this.projects = projects;
        }
    }

    private final MutableLiveData<List<CombinedPoint>> data=new MutableLiveData<>();

    public CombinedViewModel(){
        Random r=new Random(20260109);
        String[] months = {"1月","2月","3月","4月","5月","6月","7月","8月","9月","10月","11月","12月"};
        List<CombinedPoint> list=new ArrayList<>();
        for (String month : months) {
            float hours=40+r.nextInt(80);//40~120
            float proj=1+r.nextInt(6); //1~6
            list.add(new CombinedPoint(month,hours,proj));
        }
        data.setValue(list);
    }

    public LiveData<List<CombinedPoint>> getData(){
        return data;
    }
}
