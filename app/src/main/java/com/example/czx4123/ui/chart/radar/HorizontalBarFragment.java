package com.example.czx4123.ui.chart.radar;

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
import com.github.mikephil.charting.charts.RadarChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.RadarData;
import com.github.mikephil.charting.data.RadarDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;

public class HorizontalBarFragment extends BaseFragment2 {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root=inflater.inflate(R.layout.fragment_radar,container,false);
        RadarChart chart=root.findViewById(R.id.radarChart);

        HorizontalBarViewModel vm=new ViewModelProvider(this).get(HorizontalBarViewModel.class);
        vm.getLabels().observe(getViewLifecycleOwner(),labels ->{
            vm.getEntries().observe(getViewLifecycleOwner(),entries->{

                RadarDataSet set=new RadarDataSet(entries,"掌握度（0-100）");
                set.setColor(Color.rgb(15,157,88));
                set.setValueTextColor(Color.DKGRAY);
                set.setValueTextSize(10f);
                set.setLineWidth(2f);


                chart.setData(new RadarData(set));
                chart.invalidate();

                XAxis xAxis=chart.getXAxis();
                xAxis.setTextSize(12f);
                xAxis.setValueFormatter(new ValueFormatter() {
                    @Override
                    public String getFormattedValue(float value, AxisBase axis) {
                        int idx = (int) value;
                        if (idx < 0 || idx >= labels.size()) return "";
                        return labels.get(idx);
                    }
                });

                YAxis yAxis=chart.getYAxis();
                yAxis.setAxisMinimum(0f);
                yAxis.setAxisMaximum(100f);
                yAxis.setLabelCount(5,true);

                chart.setRotationEnabled(false);
                chart.setTouchEnabled(false);


                Description d=chart.getDescription();
                d.setText("C/C++：模块支持度");
                d.setTextSize(13f);

                chart.animateX(1200);

            });

        });
        return root;
    }
}
