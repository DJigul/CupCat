package com.example.capcat;

public class Explosion extends drawObj{
    byte speed, frame = 0;
    public Explosion(byte speed, Game_Canvas c, double x, double y){
        this.speed=speed;
        this.canvas=c;
        this.bitmap=Cash.explosion2;
        this.x=x;
        this.y=y;
    }

    @Override
    public void update(){
        if(frame==speed)this.bitmap=Cash.explosion1;
        else if (frame==speed*2)dead=true;
        canvas.addToObj(this);
        frame++;
    }
}
