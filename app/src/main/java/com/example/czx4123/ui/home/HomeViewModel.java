package com.example.czx4123.ui.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;

import com.example.czx4123.bean.NewsBean;
import com.example.czx4123.utils.NetUtil;
import com.github.leonardoxh.livedatacalladapter.Resource;

import java.util.List;

public class HomeViewModel extends ViewModel {



    public LiveData<List<NewsBean>> getNewsList() {
        LiveData<Resource<List<NewsBean>>> newsList = NetUtil.get().getNewsList();
        System.out.println("newsList:"+newsList);
        return Transformations.map(NetUtil.get().getNewsList(), Resource::getResource);
    }

    public LiveData<List<NewsBean>> getAdList() {
        return Transformations.map(NetUtil.get().getAdList(), Resource::getResource);
    }
}