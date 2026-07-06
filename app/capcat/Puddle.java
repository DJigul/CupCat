package com.example.capcat;

public class Puddle extends drawObj{

    public Puddle(Game_Canvas canvas, Cups curent_cup){
        this.canvas=canvas;
        this.bitmap=Cash.puddle;
        Spy.reportEvent(new Event(Event.EventType.spawn_puddle));
        this.x = curent_cup.x;
        this.y=generalVar.floor_y-1;
        canvas.run.explosions.add(new Explosion(Info.explosion_puddle_speed, canvas, curent_cup.x, this.y-16*8));//создание взрыва
    }
    @Override
    public void update(){
        canvas.addToObj(this);
        if(transparency>0)transparency-=4;
        else dead=true;
        if(transparency<0)transparency=0;//на всякий случай тк прозрачность не должна быть в минусе
    }
}
