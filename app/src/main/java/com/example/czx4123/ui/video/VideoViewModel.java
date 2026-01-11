package com.example.czx4123.ui.video;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;

import com.example.czx4123.bean.NewsBean;
import com.example.czx4123.bean.VideoBean;
import com.example.czx4123.utils.NetUtil;
import com.github.leonardoxh.livedatacalladapter.Resource;

import java.util.List;

public class VideoViewModel extends ViewModel {

    public LiveData<List<VideoBean>> getVideoList() {
        return Transformations.map(NetUtil.get().getVideoList(), Resource::getResource);
    }
}