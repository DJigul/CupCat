package com.example.capcat;

import android.graphics.Canvas;
import android.graphics.Paint;

public class Hearts {
    public static void subtractLives(ParticleManager particleManager){
        if(generalVar.lives>1)particleManager.addParticles(generalVar.lives*100+(Cash.heart.getWidth()/2), 170+(Cash.heart.getHeight()/2), Cash.heart, (byte)15, (byte)5, (byte)4);
        if(generalVar.lives>0)generalVar.lives--;
    }
    public static void drawHearts(Canvas canvas){
        if(generalVar.lives>0) {
            for (int i = 0; i < generalVar.lives; i++) {
                canvas.drawBitmap(Cash.heart, 100 + (i * 100), 170, new Paint());
            }
        }else{
            canvas.drawBitmap(Cash.broken_heart, 100-(3*8), 170, new Paint());
        }
    }

}
