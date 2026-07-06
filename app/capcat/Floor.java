package com.example.capcat;


public class Floor extends drawObj{
    public Floor(Game_Canvas canvas){
        this.canvas=canvas;
        this.bitmap=Cash.floor;
        x=0;
        y=Info.screen_height/2+57*8;
        generalVar.floor_y=y;
    }

    @Override
    public void update() {

        canvas.addToObj(this);
    }
}
