package com.example.czx4123.ui.home.python;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;

import com.example.czx4123.bean.NewsBean;
import com.example.czx4123.bean.PythonBean;
import com.example.czx4123.utils.NetUtil;
import com.github.leonardoxh.livedatacalladapter.Resource;

import java.util.List;

public class PythonViewModel extends ViewModel {
    // TODO: Implement the ViewModel
    public LiveData<List<PythonBean>> getPythonList() {
        return Transformations.map(NetUtil.get().getPythonList(), Resource::getResource);
    }
}