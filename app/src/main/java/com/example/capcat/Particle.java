package com.example.capcat;

import android.graphics.Bitmap;

public class Particle extends drawObj{
    byte summandY, summandX;//куда идти
    int speed_vanishing;
    public Particle (Game_Canvas canvas,Bitmap image, double x, double y, byte max_speed, byte speed_vanishing){
        this.x=x; this.y=y;
        this.bitmap=Bitmap.createBitmap(image, (int)(Math.random()*(image.getWidth()-16)), (int)(Math.random()*(image.getHeight()-16)), 16, 16);
        summandX = (byte)(-max_speed+(Math.random()*max_speed*2));
        summandY = (byte)(-max_speed+(Math.random()*max_speed*2));
        this.canvas = canvas;
        this.angle = (byte)(Math.random()*360);
        this.speed_vanishing = speed_vanishing;
    }
    public Particle (Game_Canvas canvas,Bitmap image, double x, double y, byte directionX, byte directionY, byte speed_vanishing){
        try {
            this.x = x;
            this.y = y;
            this.bitmap = Bitmap.createBitmap(image, (int) (Math.random() * (image.getWidth() - 16)), (int) (Math.random() * (image.getHeight() - 16)), 16, 16);
            summandX = directionX;
            summandY = directionY;
            this.canvas = canvas;
            this.angle = (byte) (Math.random() * 360);
            this.speed_vanishing = speed_vanishing;
        } catch (Exception e) {
            //ну нормального логирования в игре нет так что пофек
        }
    }
    @Override
    public void update(){
        if(transparency>0)this.transparency-=speed_vanishing;
        else dead=true;
        if(transparency<0)transparency=0;
        x+=summandX; y+=summandY;
        canvas.addToObj(this);
    }
}
