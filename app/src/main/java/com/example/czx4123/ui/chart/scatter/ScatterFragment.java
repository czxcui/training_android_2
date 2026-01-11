package com.example.czx4123.ui.chart.scatter;

import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;

import com.example.czx4123.R;
import com.example.czx4123.base.BaseFragment2;
import com.github.mikephil.charting.charts.BubbleChart;
import com.github.mikephil.charting.charts.ScatterChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BubbleData;
import com.github.mikephil.charting.data.BubbleDataSet;
import com.github.mikephil.charting.data.ScatterData;
import com.github.mikephil.charting.data.ScatterDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;

public class ScatterFragment extends BaseFragment2 {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root=inflater.inflate(R.layout.fragment_scatter,container,false);
        ScatterChart chart=root.findViewById(R.id.scatterChart);

        ScatterViewModel vm=new ViewModelProvider(this).get(ScatterViewModel.class);

            vm.getEntries().observe(getViewLifecycleOwner(),entries->{

                ScatterDataSet set=new ScatterDataSet(entries,"投放金额 vs 转化数");
                set.setColor(Color.rgb(171,71,188));
                set.setScatterShapeSize(10f);
                set.setValueTextSize(8f);
                set.setValueTextColor(Color.DKGRAY);

                chart.setData(new ScatterData(set));
                chart.getAxisRight().setEnabled(false);
                chart.invalidate();

                Description d=chart.getDescription();
                d.setText("网络营销：投放-转化散点图");
                d.setTextSize(14f);
                d.setTextAlign(Paint.Align.CENTER);
                d.setPosition(540f,90f);

                chart.animateX(1200);

            });


        return root;
    }
}
