package com.example.czx4123.ui.me.calendar;


import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.prolificinteractive.materialcalendarview.DayViewDecorator;
import com.prolificinteractive.materialcalendarview.DayViewFacade;
import com.prolificinteractive.materialcalendarview.spans.DotSpan;

import java.util.Collection;
import java.util.HashSet;

// 这个类负责给日历加“点”
public class EventDecorator implements DayViewDecorator {

    private final int color;
    private final HashSet<CalendarDay> dates;

    public EventDecorator(int color, Collection<CalendarDay> dates) {
        this.color = color;
        this.dates = new HashSet<>(dates);
    }

    @Override
    public boolean shouldDecorate(CalendarDay day) {
        // 判断当前渲染的日期是否在我们的列表中
        return dates.contains(day);
    }

    @Override
    public void decorate(DayViewFacade view) {
        // 在日期下方画一个半径为 5px 的点
        view.addSpan(new DotSpan(5,color));
    }
}
