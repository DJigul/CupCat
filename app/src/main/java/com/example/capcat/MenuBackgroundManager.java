package com.example.capcat;

import android.graphics.Canvas;

import java.util.ArrayList;

public class MenuBackgroundManager {//многа букф
    private ArrayList<coffeeObj> coffee_list = new ArrayList<>();
    private byte counter = 0;//первое нормальное название переменной
    public void addObj(){
        counter++;
        if(counter>=Info.menuBackgroundCooldown){
            coffee_list.add(new coffeeObj());
            counter=0;
        }
    }
    public void update(Canvas canvas){
        for(coffeeObj coffee:coffee_list){
            coffee.update(canvas);
        }
        coffee_list.removeIf(coffee -> coffee.dead);
    }

}
