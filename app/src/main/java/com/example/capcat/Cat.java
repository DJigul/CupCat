package com.example.capcat;

import android.graphics.Bitmap;
import android.graphics.Rect;

//отвечает за расположение и состояния кота на экране
public class Cat extends drawObj{

    short dead_frames = 0;//это умное решение (наверное)
    public boolean is_visible = true;
    Bitmap cat_open_mouth, cat_sleepy, cat_normal, cat_happy, cat_very_happy, cat_shocked;
    private byte catTail = 9*8;//хвост кота - хвосту можно выходить за границы экрана
    double last_touch_X = -1;//-1 - особое значение говорящее о том что надо взять эту переменную
    double difference;//разница между текущим и прошлым касанием
//==========Обозначение переменных родительского класса=========
public Cat(Game_Canvas c) {

    cat_open_mouth = Cash.cat_open_mouth;
    cat_sleepy = Cash.cat_sleepy;
    cat_normal = Cash.cat;
    cat_happy = Cash.cat_happy;
    cat_very_happy = Cash.cat_very_happy;
    cat_shocked = Cash.cat_shocked;



    this.bitmap = cat_normal;
    this.canvas = c;
    if(Info.screen_wight>0 && Info.screen_height>0){
        x=Info.screen_wight/2-bitmap.getWidth()/2;
        y=Info.screen_height/2;//половина экрана - так кот хорошо попадает
        }

    //android.util.Log.d("CAT_UPDATE", "x=" + x + " life_finger=" + canvas.isTouch() + " last_touch_X=" + last_touch_X);
}

//==========Изменение позиции Кота===========
    //float cat_offsetX = 0, cat_offsetY=0;
    @Override
    public void update(){
    //позже будут более точные расчёты
        if(canvas.isTouch()) {
            if (last_touch_X != -1) {
                if(Info.difficulty.equals("Easy")) {
                    difference = canvas.getTouchX() - last_touch_X;//формула неспроста такая - в комментариях её рассписывать не буду - короче так надо
                }
                else {
                    difference = (canvas.getTouchX() - last_touch_X) * ((double) generalVar.caffeine / (Info.bar_max_caffeine / 2));//формула неспроста такая - в комментариях её рассписывать не буду - короче так надо
                }
                x += difference;
            }
            last_touch_X = canvas.getTouchX();
        }else{
            last_touch_X=-1;
        }
        //ограничение к отрисовке
        if(x<0)x=0;
        if((x+bitmap.getWidth())-catTail>Info.screen_wight)x=Info.screen_wight-bitmap.getWidth()+catTail;

        if(generalVar.caffeine<200)this.bitmap=cat_sleepy;
        else if (generalVar.caffeine>3000)this.bitmap=cat_very_happy;
        else if (generalVar.caffeine>1300)this.bitmap=cat_happy;
        else this.bitmap=cat_normal;

        for (Cups cup : canvas.run.cups) {
            if (!cup.dead
                    && Math.abs(cup.x - x) < 150 + cup.bitmap.getWidth()
                    && cup.y + cup.bitmap.getHeight() > y + 9 * 8 - 150  // не выше чем на 150 над ртом
                    && cup.y < y + 9 * 8 + 2 * 8) {                     // не ниже рта
                this.bitmap = cat_open_mouth;
                break;
            }
        }
        if(dead_frames<=0)is_visible=true;//на всякий
        else{
            this.bitmap=cat_shocked;
            dead_frames--;
            if(dead_frames%5==0)is_visible=!is_visible;
        }

        //кофейная зависимость кота
        //cat_offsetX=generalVar.caffeine/Info.bar_max_caffeine*(int)(1-Math.random());
        //cat_offsetY=generalVar.caffeine/Info.bar_max_caffeine*(int)(1-Math.random());

        if(is_visible) canvas.addToObj(this);
    }

    public android.graphics.Rect getMouthHitbox() {
        if(Info.difficulty.equals("Easy")){
            return new Rect(
                    (int)(x),
                    (int)(y),
                    (int)(x+bitmap.getWidth()-catTail),
                    (int)(y+bitmap.getHeight())
            );
    }else {
            return new android.graphics.Rect(
                    (int) x + 14 * 8,   // ← 14 пикселей * 8 = 112
                    (int) y + 9 * 8,    // ← 9 * 8 = 72
                    (int) x + 14 * 8 + 5 * 8,   // ширина 40
                    (int) y + 9 * 8 + 2 * 8     // высота 16
            );
        }
    }
    public android.graphics.Rect getLegsHitbox() {
        return new android.graphics.Rect(
                (int)x + 7 * 8,
                (int)y + 56 * 8,
                (int)x + (21 + 6) * 8,
                (int)y + 57 * 8
        );
    }


}
