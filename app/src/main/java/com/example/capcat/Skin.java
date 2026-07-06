package com.example.capcat;

public class Skin extends drawObj{
    Cat cat;
    public Skin(Cat cat, Game_Canvas canvas){
        this.canvas=canvas;this.cat=cat;
        this.bitmap=Info.current_skin.bitmap;
    }
    @Override
    public void update(){
        if(Info.current_skin!=null&&cat.is_visible) {
            x = cat.x + Info.current_skin.offset_x;
            y = cat.y + Info.current_skin.offset_y;
            canvas.addToObj(this);
        }
    }
}
