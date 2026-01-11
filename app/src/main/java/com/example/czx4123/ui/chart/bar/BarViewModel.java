package com.example.czx4123.ui.chart.bar;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.czx4123.bean.BarBean;
import com.example.czx4123.bean.LineBean;

import java.util.ArrayList;
import java.util.List;

public class BarViewModel extends ViewModel {
    // TODO: Implement the ViewModel
    private final MutableLiveData<List<BarBean>> barList;

    public BarViewModel() {
        this.barList = new MutableLiveData<>();
        String[] years = new String[]{"应届生","1-2年","2-3年",
                "3-5年","5-8年","8-10年","10年"};
        int[] salaries1 = {6000,13000,20000,26000,35000,50000,100000};
        int[] salaries2 = {4000,10000,15000,19000,20000,40000,70000};
        List<BarBean> list=new ArrayList<>();
        for (int i = 0; i < years.length; i++) {
            list.add(new BarBean(new LineBean(years[i],salaries1[i]),new LineBean(years[i],salaries2[i])));
        }
        this.barList.setValue(list);
    }

    public LiveData<List<BarBean>> getBarList() {
        return barList;
    }
}