package com.example.capcat;

import android.graphics.Bitmap;

public class skinObj {
    String name;
    int offset_y, offset_x;
    Bitmap bitmap;
    public skinObj(String name, int offset_x, int offset_y, Bitmap bitmap){
        this.name=name;this.offset_y=offset_y;this.offset_x=offset_x;this.bitmap=bitmap;
    }
}
