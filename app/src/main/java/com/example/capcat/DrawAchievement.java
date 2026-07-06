package com.example.capcat;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

public class DrawAchievement {
    Paint paint = new Paint();
    public short wight = (short)(Info.screen_wight/1.5);
    public void draw(int x, int y, Achievement achievement, Canvas canvas){
        paint.setColor(Color.BLACK);
        canvas.drawRect(x-5, y-5, x+wight+5, y+200+5, paint);
        paint.setColor(Color.rgb(219, 174, 125));
        canvas.drawRect(x, y, x+wight, y+200, paint);
        paint.setColor(Color.rgb(80, 50, 30));
        paint.setTypeface(Info.comicFont);
        paint.setTextSize(44);
        canvas.drawText(achievement.name, Info.screen_wight/2-paint.measureText(achievement.name)/2, y+paint.getTextSize(), paint);
        paint.setTextSize(22);
        canvas.drawText(achievement.description, Info.screen_wight/2-paint.measureText(achievement.description)/2, y+100, paint);
        double wight_progress = (double) achievement.progress / achievement.target_progress;        canvas.drawRect(x, y+150, (int)(x+wight*wight_progress), y+200, paint);
        paint.setColor(Info.mainColor);
        String progressText = "Progress - " + achievement.progress +"/"+achievement.target_progress;
        canvas.drawText(progressText, Info.screen_wight/2-paint.measureText(progressText)/2, y+150+paint.getTextSize(), paint);
    }
}
