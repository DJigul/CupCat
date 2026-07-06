package com.example.capcat;

import android.graphics.Paint;
import android.graphics.Rect;

public class ScrollPanel{
    Rect mainRect;
    public int max_scroll = 0;
    Paint paint = new Paint();
    public int offset = 0;
    public int old_y = -1;
    public ScrollPanel(int x, int y, int wight, int height){
        mainRect = new Rect(x, y, wight, height);
    }
    public Rect getRect(){return mainRect;}
    public void writeScroll(int y){
        if (old_y != -1){
            offset -= old_y - y;
        }
        old_y=y;
        if (offset > 0) offset = 0;
        else if (offset<-max_scroll)offset=-max_scroll;
    }
}
