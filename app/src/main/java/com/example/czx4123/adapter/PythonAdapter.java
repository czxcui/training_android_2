package com.example.czx4123.adapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.czx4123.R;
import com.example.czx4123.bean.PythonBean;

import java.util.List;

public class PythonAdapter extends BaseQuickAdapter<PythonBean, BaseViewHolder> {
    public PythonAdapter(int layoutResId, @Nullable List<PythonBean> data) {
        super(layoutResId, data);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, PythonBean pythonBean) {
        holder.setText(R.id.textView,pythonBean.getAddress());
        holder.setText(R.id.textView2,pythonBean.getContent());
        holder.setText(R.id.textView3,pythonBean.getOpen_class());
    }
}
