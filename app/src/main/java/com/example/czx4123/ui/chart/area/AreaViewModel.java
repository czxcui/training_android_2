package com.example.czx4123.ui.chart.area;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AreaViewModel extends ViewModel {

    public static  class  Point{
        public  final String label;//周标签
        public  final float value;//指数


        public Point(String label, float value) {
            this.label = label;
            this.value = value;
        }
    }

    private final MutableLiveData<List<Point>> points=new MutableLiveData<>();

    public AreaViewModel(){
        // 重新生成：12 周数据（你想 30 天也可以）
        Random r=new Random(System.currentTimeMillis());// 每次启动都不同
        List<Point> list=new ArrayList<>();

        float base=68f+r.nextFloat()*6f; // 初始 68~74
        for (int i = 0; i <= 12; i++) {
            // 趋势：每周略提升 0.8~1.6
            base+=0.8f+r.nextFloat()*0.8f;

            //波动：-4~+4
            float noise=(r.nextFloat()-0.5f)*8f;

            float v=base+noise;
            v=Math.max(50f,Math.min(98f,v)); // 限制到合理区间

            list.add(new Point("W"+i,v));

        }

        points.setValue(list);

    }
    public LiveData<List<Point>> getPoints() { return points; }

}
