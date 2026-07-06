package com.example.capcat;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;

public class CaffeineBar{//полоска "бодрости"
    private Paint paint;
    public CaffeineBar(){
        paint=new Paint();
        paint.setTextSize(44);
        paint.setTypeface(Info.comicFont);
    }
    public void update() { // ← логика отдельно
        if (generalVar.caffeine > 0) {
            generalVar.caffeine--;
        } else {
            if(MusicPlayer.enabled())MusicPlayer.setMusic(MusicPlayer.dead_music);
            generalVar.death = true;
            generalVar.caffeine=0;
            generalVar.death_description = "You fell asleep.";
        }
    }
    public void drawBar(Canvas canvas){
        paint.setColor(Color.rgb(245, 165, 122));
        canvas.drawRect(new Rect(50, 50, Info.screen_wight-50, 150),paint);
        double percent = (double) generalVar.caffeine / Info.bar_max_caffeine;
        if(percent>1)percent=1;
        paint.setColor(Color.rgb(130, 101, 75));
        canvas.drawRect(60, 60, (float)(60 + (Info.screen_wight - 120) * percent), 140, paint);
        String txt_coffee = "Cat Energy(" + generalVar.caffeine + ")";
        paint.setColor(Color.rgb(240, 197, 155));
        canvas.drawText(txt_coffee, Info.screen_wight/2-paint.measureText(txt_coffee)/2, 110, paint);
    }
}
