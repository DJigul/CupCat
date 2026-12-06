package com.example.capcat;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

public class LoaderCanvas extends View {
    //TODO - тряска кота (нерабочие куски кода) а также баг с открытием скина ачивкой (для открытия скина нужно ещё раз выполнить условие ачивки/перезапустить игру)
    private Paint brush = new Paint();

    public LoaderCanvas(Context context) {
        super(context);
    }
    int width = 0;

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.scale(Info.scale_x, Info.scale_y);
        canvas.drawColor(Color.GRAY);

        width += ((Info.screen_wight*(Info.percentsLoading/100f))-width)*0.10;

        brush.setColor(Color.rgb(240, 197, 155));
        canvas.drawRect(0,0, width, Info.screen_height, brush);

        brush.setColor(Color.BLACK);
        brush.setTextSize(60);
        canvas.drawText("Loading... ("+Info.percentsLoading+"%)",
                Info.screen_wight/2-brush.measureText("Loading... ("+Info.percentsLoading+"%)")/2,
                Info.screen_height/2-brush.getTextSize()/2,brush);

        canvas.restore();
        postInvalidateDelayed(1000 / Info.fps);
    }
}
