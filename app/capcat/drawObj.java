package com.example.capcat;

import android.graphics.Bitmap;

public class drawObj {
    public Bitmap bitmap;
    public double x;
    public double y;
    public double angle;
    public boolean dead = false;
    public short transparency = 255;
    public Game_Canvas canvas;
    public Menu_Canvas menu_canvas;

    public drawObj getObj(){
           return this;
    }

    public void update(){
    }
    //геттер хибокса
    public android.graphics.Rect getHitbox() {
        // По умолчанию — вся картинка
        return new android.graphics.Rect(
                (int)x,
                (int)y,
                (int)x + bitmap.getWidth(),
                (int)y + bitmap.getHeight()
        );
    }
}
