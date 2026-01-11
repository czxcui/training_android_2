package com.example.czx4123.ui.chart.combined;

import android.graphics.Color;
import android.graphics.Paint;
import android.health.connect.datatypes.units.Length;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;

import com.example.czx4123.R;
import com.example.czx4123.base.BaseFragment2;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;

import java.util.ArrayList;
import java.util.List;

public class CombinedFragment extends BaseFragment2 {


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root=inflater.inflate(R.layout.fragment_combined,container,false);
        CombinedChart chart=root.findViewById(R.id.combinedChart);

        CombinedViewModel vm=new ViewModelProvider(this).get(CombinedViewModel.class);
        vm.getData().observe(getViewLifecycleOwner(),points->{
            List<BarEntry> barEntries=new ArrayList<>();
            List<Entry> lineEntries=new ArrayList<>();

            for (int i = 0; i < points.size(); i++) {
                barEntries.add(new BarEntry(i,points.get(i).studyHours));
                // 让折线在同一个坐标系更“可见”，把项目数放大到 10 倍
                lineEntries.add(new Entry(i,points.get(i).projects*10f));
            }

            BarDataSet barSet=new BarDataSet(barEntries,"学习时长（小时）");
            barSet.setColor(Color.rgb(66,133,244));
            barSet.setValueTextColor(Color.DKGRAY);

            LineDataSet lineSet=new LineDataSet(lineEntries,"项目数（x10）");
            lineSet.setColor(Color.rgb(219,68,55));
            lineSet.setLineWidth(3f);
            lineSet.setValueTextColor(Color.DKGRAY);

            CombinedData combinedData=new CombinedData();
            combinedData.setData(new BarData(barSet));
            combinedData.setData(new LineData(lineSet));

            chart.setData(combinedData);
            chart.invalidate();

            XAxis xAxis=chart.getXAxis();
            xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
            xAxis.setGranularity(1f);
            xAxis.setValueFormatter(new ValueFormatter() {
                @Override
                public String getFormattedValue(float value, AxisBase axis) {
                    int idx = (int) value;
                    if (idx < 0 || idx >= points.size()) return "";
                    return points.get(idx).month;
                }
            });

            chart.getAxisRight().setEnabled(false);

            Legend legend=chart.getLegend();
            legend.setHorizontalAlignment(Legend.LegendHorizontalAlignment.RIGHT);
            legend.setVerticalAlignment(Legend.LegendVerticalAlignment.TOP);

            Description d=chart.getDescription();
            d.setText("Python：学习时长 vs 项目数");
            d.setTextSize(14f);
            d.setTextAlign(Paint.Align.CENTER);
            d.setPosition(540f,90f);

            chart.animateX(1200);

        });
        return root;
    }
}
