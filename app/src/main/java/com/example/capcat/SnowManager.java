package com.example.capcat;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;

import java.util.ArrayList;

public class SnowManager {
    //за пару минут накидал эту хрень
    //костыльная но рабочая
    static byte frame = 0;
    static ArrayList<snow> snows = new ArrayList<>();
    public static void update_and_draw(Canvas canvas, Paint paint){
        if(!Info.winter)return;
        frame++;
        if(frame>=4) {
            snows.add(new snow());
            frame=0;
        }
        snows.removeIf(snow -> snow.dead);
        for (snow snow:snows){
            snow.update();
            snow.draw(canvas,paint);
        }

    }

    private static class snow{
        //похож на партикл но имеет другую структуру движения
        byte size = 16;
        Bitmap bitmap=Bitmap.createBitmap(
            Cash.snow,
            (int)(Math.random()*(Cash.snow.getWidth()-size)),
            (int)(Math.random()*(Cash.snow.getHeight()-size)),
                size, size);
        float x,y = - 30, alfa=255, speed;
        snow(){
            speed=(float)Math.random()*3+2;
            x=(float)(Math.random()*Info.screen_wight);
        }
        byte хз_как_назвать = 1;
        byte frame=20;
        float spedX=0f;
        void update(){
            frame++;
            if(frame>=40){
                frame=0;
                хз_как_назвать*=-1;
            }
            spedX+=0.1f*хз_как_назвать;
            x+=spedX;
            y+=speed;
            alfa-=0.5f;
            if(alfa<=0)dead=true;
        }
        void draw(Canvas canvas, Paint brush){
            brush.setAlpha((int)alfa);
            canvas.drawBitmap(
                    bitmap,
                    x,
                    y,
                    brush
            );
            brush.setAlpha(255);
        }
        boolean dead=false;

    }
}
