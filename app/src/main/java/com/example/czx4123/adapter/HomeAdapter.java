package com.example.czx4123.adapter;

import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;


import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.czx4123.R;
import com.example.czx4123.bean.NewsBean;
import com.example.czx4123.utils.NetUtil;

import java.util.List;

public class HomeAdapter extends BaseMultiItemQuickAdapter<NewsBean, BaseViewHolder> {

    public HomeAdapter(@Nullable List<NewsBean> data) {
        super(data);

        addItemType(1, R.layout.item_home1);
        addItemType(2, R.layout.item_home2);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, NewsBean item) {
        switch (holder.getItemViewType()){
            case 1:
                holder.setText(R.id.textView,item.getNewsName());
                holder.setText(R.id.textView2,item.getNewsTypeName());
                Glide.with(getContext()).load(NetUtil.BASE_URL+item.getImg1())
                        .into((ImageView)holder.getView(R.id.imageView));
                break;
            case 2:
                holder.setText(R.id.textView,item.getNewsName());
                holder.setText(R.id.textView2,item.getNewsTypeName());
                Glide.with(getContext()).load(NetUtil.BASE_URL+item.getImg1())
                        .into((ImageView)holder.getView(R.id.imageView) );
                Glide.with(getContext()).load(NetUtil.BASE_URL+item.getImg2())
                        .into((ImageView)holder.getView(R.id.imageView2) );
                Glide.with(getContext()).load(NetUtil.BASE_URL+item.getImg2())
                        .into((ImageView)holder.getView(R.id.imageView3) );
                break;
            default:
                break;
        }
    }
}
