package com.example.czx4123.ui.chart.candle;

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
import com.example.czx4123.ui.chart.radar.HorizontalBarViewModel;
import com.github.mikephil.charting.charts.CandleStickChart;
import com.github.mikephil.charting.charts.RadarChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.CandleDataSet;
import com.github.mikephil.charting.data.RadarData;
import com.github.mikephil.charting.data.RadarDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;

public class CandleFragment extends BaseFragment2 {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root=inflater.inflate(R.layout.fragment_candle,container,false);
        CandleStickChart chart=root.findViewById(R.id.candleChart);

        CandleViewModel vm=new ViewModelProvider(this).get(CandleViewModel.class);
        vm.getWeeks().observe(getViewLifecycleOwner(),weeks ->{
            vm.getEntries().observe(getViewLifecycleOwner(),entries->{

                CandleDataSet set=new CandleDataSet(entries,"评分波动（1~5）");
                set.setDecreasingColor(Color.rgb(219,68,55));
                set.setIncreasingColor(Color.rgb(15,157,88));
                set.setShadowColor(Color.DKGRAY);
                set.setValueTextColor(Color.DKGRAY);


                chart.setData(new CandleData(set));
                chart.invalidate();

                XAxis xAxis=chart.getXAxis();
                xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
                xAxis.setGranularity(1f);
                xAxis.setValueFormatter(new ValueFormatter() {
                    @Override
                    public String getFormattedValue(float value, AxisBase axis) {
                        int idx = (int) value;
                        if (idx < 0 || idx >= weeks.size()) return "";
                        return weeks.get(idx);
                    }
                });

                chart.getAxisRight().setEnabled(false);


                Description d=chart.getDescription();
                d.setText("ios：App评分波动（k线）");
                d.setTextSize(13f);
                d.setTextAlign(Paint.Align.CENTER);
                d.setPosition(540f,90f);

                chart.animateX(1200);

            });

        });
        return root;
    }
}
