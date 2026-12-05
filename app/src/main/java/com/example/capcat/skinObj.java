package com.example.capcat;


import android.graphics.Bitmap;

import java.util.Arrays;

public class skinObj extends drawObj{
    String official_name, name, howUnlock = "Secret promo code";
    int offset_y, offset_x;
    boolean isUnlock;



    public skinObj(String official_name, String name, int offset_x, int offset_y, Bitmap bitmap,String[] listUnlocked){
        this.official_name = official_name; this.name=name; this.offset_y=offset_y;this.offset_x=offset_x;this.bitmap=bitmap;this.isUnlock= Arrays.asList(listUnlocked).contains(official_name);
    }

    public skinObj(String official_name, String name, int offset_x, int offset_y, Bitmap bitmap,Achievement achievement, String[] listUnlocked){
        howUnlock="Complete '"+achievement.name+"'";
        achievement.connect(this);
        this.official_name = official_name; this.name=name; this.offset_y=offset_y;this.offset_x=offset_x;this.bitmap=bitmap;this.isUnlock= Arrays.asList(listUnlocked).contains(official_name);
    }
    public skinObj(String official_name, String name, int offset_x, int offset_y, Bitmap bitmap, boolean isUnlock){
        howUnlock="";
        this.official_name = official_name; this.name=name; this.offset_y=offset_y;this.offset_x=offset_x;this.bitmap=bitmap;this.isUnlock=isUnlock;
    }
    public void update(Cat cat, Game_Canvas canvas){
        if(bitmap==null)return;
        if(Info.current_skin!=null&&cat.is_visible) {
            x = cat.x + Info.current_skin.offset_x;
            y = cat.y + Info.current_skin.offset_y;
            canvas.addToObj(this);
        }
    }
}
