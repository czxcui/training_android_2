package com.example.czx4123.ui.chart.bubble;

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
import com.github.mikephil.charting.charts.RadarChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BubbleData;
import com.github.mikephil.charting.data.BubbleDataSet;
import com.github.mikephil.charting.data.RadarData;
import com.github.mikephil.charting.data.RadarDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;

public class BubbleFragment extends BaseFragment2 {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root=inflater.inflate(R.layout.fragment_bubble,container,false);
        BubbleChart chart=root.findViewById(R.id.bubbleChart);

        BubbleViewModel vm=new ViewModelProvider(this).get(BubbleViewModel.class);
        vm.getLabels().observe(getViewLifecycleOwner(),labels ->{
            vm.getEntries().observe(getViewLifecycleOwner(),entries->{

                BubbleDataSet set=new BubbleDataSet(entries,"薪资（k）& 难度（汽包大小）");
                set.setColor(Color.rgb(244,180,0));
                set.setValueTextColor(Color.DKGRAY);


                chart.setData(new BubbleData(set));
                chart.invalidate();

                XAxis xAxis=chart.getXAxis();
                xAxis.setGranularity(1f);
                xAxis.setValueFormatter(new ValueFormatter() {
                    @Override
                    public String getFormattedValue(float value, AxisBase axis) {
                        int idx = (int) value;
                        if (idx < 0 || idx >= labels.size()) return "";
                        return labels.get(idx);
                    }
                });


                chart.getAxisRight().setEnabled(false);


                Description d=chart.getDescription();
                d.setText("前端与移动：技术热度气泡图");
                d.setTextSize(14f);
                d.setTextAlign(Paint.Align.CENTER);
                d.setPosition(540f,90f);

                chart.animateX(1200);

            });

        });
        return root;
    }
}
