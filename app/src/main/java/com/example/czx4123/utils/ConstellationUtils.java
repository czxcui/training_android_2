package com.example.czx4123.utils;

public class ConstellationUtils {
    public static final  String[] constellationArr={
            "水瓶座", "双鱼座", "白羊座", "金牛座", "双子座", "巨蟹座",
            "狮子座", "处女座", "天秤座", "天蝎座", "射手座", "摩羯座"
    };
    public  static final  String[] constellationIcons={
            "♒", "♓", "♈", "♉", "♊", "♋",
            "♌", "♍", "♎", "♏", "♐", "♑"
    };
    public static final int[] dayArr={
            20, 19, 21, 20, 21, 22, 23, 23, 23, 24, 22, 22
    };

    /**
     * 根据月日获取星座名称
     * @param month 1-12
     * @param day 1-31
     * @return
     */
    public static String getName(int month,int day){
        return constellationArr[getIndex(month,day)];
    }



    /**
     * 根据月日获取星座图标 (Emoji)
     */
    public static String getIcon(int month,int day){
        return constellationIcons[getIndex(month,day)];
    }


    private static int getIndex(int month, int day) {
        // 简单算法：如果日期小于分界线，就是上一个月对应的星座
        int index=month-1;
        if(day<dayArr[month-1]){
            index=index-1;
        }
        if(index>=0){
            return index;
        }
        // 如果是1月且小于20号，index会变成-1，实际应该是摩羯座(11)
        // 但这里我们简单处理：index = 11 是摩羯 (12月)，但我们的数组可以是循环的
        return 11;
    }

    // 模拟今日运势
    public static String getFortune(String name){
        String[] fortunes={
                "今日宜低调行事，财运亨通。",
                "桃花运旺盛，适合表白。",
                "工作效率极高，可能会得到老板赏识。",
                "注意休息，身体是革命的本钱。",
                "适合学习新知识，灵感爆棚。"
        };
        int hash=name.hashCode();// 简单根据名字随机
        return fortunes[Math.abs(hash)%fortunes.length];
    }
}
