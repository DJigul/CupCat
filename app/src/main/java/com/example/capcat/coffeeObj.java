package com.example.capcat;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

public class coffeeObj {//так как я криво написал меню канвас этот объект самостоятельный
    boolean dead = false;
    float x,y;
    short angle, transparency;
    Bitmap bitmap = Cash.coffee_bean;
    Paint p = new Paint();
    public coffeeObj(){
        y=Info.screen_height+50;
        x=(float)(Math.random()*Info.screen_wight);
        angle=(short)(Math.random()*360);
        transparency=255;
    }
    public void update(Canvas canvas){
        p.setAlpha(transparency);
        canvas.save();
        canvas.rotate(angle, x+bitmap.getWidth()/2, y+bitmap.getHeight()/2);
        canvas.drawBitmap(bitmap, x,y, p);
        canvas.restore();
        angle++;y-=6;
        if(transparency>0)transparency--;
        else  dead=true;
    }
}
