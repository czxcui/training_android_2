package com.example.czx4123.adapter;

import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.czx4123.R;
import com.example.czx4123.bean.VideoBean;
import com.example.czx4123.utils.NetUtil;

import java.util.List;

public class VideoAdapter extends BaseQuickAdapter<VideoBean, BaseViewHolder> {
    public VideoAdapter( @Nullable List<VideoBean> data) {
        super(R.layout.item_video, data);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, VideoBean videoBean) {
        Glide.with(holder.itemView).load(NetUtil.BASE_URL+videoBean.getImg())
                .into((ImageView)holder.getView(R.id.imageView));
    }
}
