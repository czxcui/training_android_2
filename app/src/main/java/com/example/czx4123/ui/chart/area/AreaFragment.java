package com.example.czx4123.ui.chart.area;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;

import com.example.czx4123.R;
import com.example.czx4123.base.BaseFragment2;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;

import java.util.ArrayList;
import java.util.List;

public class AreaFragment extends BaseFragment2 {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_area, container, false);
        LineChart chart = root.findViewById(R.id.areaChart);

        AreaViewModel vm = new ViewModelProvider(this).get(AreaViewModel.class);

        vm.getPoints().observe(getViewLifecycleOwner(), p -> {
            List<Entry> entries=new ArrayList<>();
            for (int i = 0; i < p.size(); i++) {
                entries.add(new Entry(i,p.get(i).value));// x 用顺序索引，稳定不出错
            }

            LineDataSet set=new LineDataSet(entries,"UI交付质量指数");
            set.setColor(Color.rgb(66,133,244));
            set.setLineWidth(2.5f);

            //原点
            set.setDrawCircles(true);
            set.setCircleRadius(4f);
            set.setCircleColor(Color.rgb(66,133,244));

            //面积填充（Area）
            set.setDrawFilled(true);
            set.setFillColor(Color.rgb(66,133,244));
            set.setFillAlpha(60);

            set.setMode(LineDataSet.Mode.CUBIC_BEZIER);

            set.setDrawValues(false);

            chart.setData(new LineData(set));

            XAxis xAxis=chart.getXAxis();
            xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
            xAxis.setGranularity(1f);
            xAxis.setValueFormatter(new ValueFormatter() {
                @Override
                public String getFormattedValue(float value, AxisBase axis) {
                    int idx = (int) value;
                    if (idx < 0 || idx >= p.size()) return "";
                    return p.get(idx).label;
                }
            });

            YAxis yAxis=chart.getAxisLeft();
            yAxis.setAxisMinimum(40f);
            yAxis.setAxisMaximum(100f);
            chart.getAxisRight().setEnabled(false);


            chart.setDragEnabled(false);
            chart.setScaleEnabled(false);
            chart.setPinchZoom(false);
            chart.setDoubleTapToZoomEnabled(false);

            Legend legend=chart.getLegend();
            legend.setEnabled(true);

            Description d=chart.getDescription();
            d.setEnabled(true);
            d.setText("UI设计：质量指数趋势");

            chart.invalidate();
            chart.animateY(800);
        });

        return root;
    }
}
