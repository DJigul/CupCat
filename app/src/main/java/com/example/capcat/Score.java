package com.example.capcat;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

public class Score{
    private Paint paint;

    public Score() {
        paint = new Paint();
        paint.setColor(Color.rgb(80, 50, 30));
        paint.setTextSize(44);
        paint.setTypeface(Info.comicFont);
        paint.setAntiAlias(true);
        paint.setShadowLayer(4, 2, 2, Color.BLACK);
    }
    public void drawText(Canvas canvas){
        String text = "score: " + generalVar.score;
        float textWidth = paint.measureText(text);
        canvas.drawText("score: "+generalVar.score, Info.screen_wight/2-textWidth/2, Info.screen_height-50, paint);
    }
}