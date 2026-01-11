package com.example.czx4123.ui.chart.pie;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.czx4123.bean.LineBean;
import com.example.czx4123.bean.PieBean;

import java.util.ArrayList;
import java.util.List;

public class PieViewModel extends ViewModel {
    // TODO: Implement the ViewModel
    private final MutableLiveData<List<PieBean>> pieList;

    public PieViewModel() {
        this.pieList = new MutableLiveData<>();
        String[] salaries = new String[]{"月薪8k-15k","月薪15-30k","月薪30-100k", "月薪100k+"};
        int[] percentage = {50,25,15,10};
        List<PieBean> list=new ArrayList<>();
        for (int i = 0; i < salaries.length; i++) {
            list.add(new PieBean(salaries[i],percentage[i]));
        }
        this.pieList.setValue(list);
    }

    public LiveData<List<PieBean>> getPieList() {
        return pieList;
    }
}