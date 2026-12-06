package com.example.capcat;

import static android.view.MotionEvent.ACTION_MOVE;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;

import java.util.ArrayList;

public class Game_Canvas extends View {

    //КТО ПИСАЛ ЭТО ГОВНО?!
    //а, точно...

    //Контроль нажатия
    private double touchX;
    private double touchY;
    public boolean life_finger = false;

    //Отрисовка
    Score score_draw;
    CaffeineBar bar_draw;
    public Paint brush = new Paint();//по традиции - просто кисточка
    public ArrayList<drawObj> objects = new ArrayList<>();
    Rect restart;
    Rect toMenu;


    //Цикл
    Runner run;


//---------------Запуск------------------------
    public Game_Canvas(Context context) {//остальная часть запуска находиться в onSizeChanged
        super(context);
        generalVar.set_all();
        score_draw = new Score();
        bar_draw = new CaffeineBar();
        run = new Runner(this);
        run.start();
        restart = new Rect(Info.screen_wight/2-150, Info.screen_height/2-50, Info.screen_wight/2+150, Info.screen_height/2+50);
        toMenu = new Rect(Info.screen_wight/2-150, Info.screen_height/2+100, Info.screen_wight/2+150, Info.screen_height/2+200);
    }

//--------------Отрисовка списка-----------------
    @Override
    protected void onDraw(android.graphics.Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.scale(Info.scale_x, Info.scale_y);
        canvas.drawColor(Info.mainColor);
        bar_draw.drawBar(canvas);//отрисовка кофеина (не случайно слоем ниже чашек)
        Hearts.drawHearts(canvas);


//============Отрисока drawObj=============
        for (drawObj obj : objects) {
            if (obj.bitmap != null) {
                canvas.save();//сохраним состояние
                if(obj.angle!=0) {
                    // Перемещаемся в центр картинки
                    float centerX = (float) (obj.x + obj.bitmap.getWidth() / 2);
                    float centerY = (float) (obj.y + obj.bitmap.getHeight() / 2);

                    // Поворачиваем вокруг центра
                    canvas.rotate((float) obj.angle, centerX, centerY);
                }
                brush.setAlpha(obj.transparency);
                canvas.drawBitmap(obj.bitmap, (float)obj.x, (float)obj.y, brush);//важно перед restore
                canvas.restore();//восстанавливаем состояние
                brush.setAlpha(255);//и прозраность тож
            }

        }

//--------------Всё остальное-----------------
        score_draw.drawText(canvas);//отрисовываем счёт
        if(generalVar.death){
            draw_dead(canvas);
        }

        SnowManager.update_and_draw(canvas, brush);
        canvas.restore();
    }

//-----------Обработка нажатия и заключение в переменную---------------
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        // event.getAction() говорит, что произошло: палец коснулся, двигается, отпустил
        if (event.getAction() == MotionEvent.ACTION_DOWN || event.getAction()==ACTION_MOVE) {
            life_finger=true;
            touchX = event.getX()/Info.scale_x;
            touchY = event.getY()/Info.scale_y;
        }
        else if (life_finger){
            life_finger=false;
        }
        if (generalVar.death && event.getAction() == MotionEvent.ACTION_DOWN) {
            if (restart.contains((int)touchX, (int)touchY)) {
                saveRecord();
                if (run != null) run.stop();
                Spy.write(); Spy.clsDatabase();
                generalVar.set_all();
                run = new Runner(this);
                run.start();
                MusicPlayer.stopMusic();
                return true;
            }
            if (toMenu.contains((int)touchX, (int)touchY)) {
                ((MainActivity) getContext()).setMenu();
                MusicPlayer.stopMusic();
                return true;
            }
        }
        return true; //Событие обработано
    }


    //-------------Геттеры и сеттеры-------------
    public double getTouchX() {
        return touchX;
    }
    public double getTouchY(){
        return touchY;
    }
    public boolean isTouch(){
        return life_finger;
    }

//------==Операции со списком drawObj==-----
    public void addToObj(drawObj obj){
        objects.add(obj);
    }
    public  void clsObj(){
        objects.clear();;
    }


//-=-=-=-=-Отрисовка экрана смерти-=-=-=-=-
    private void draw_dead(Canvas canvas){
        //настройка
        canvas.drawColor(android.graphics.Color.argb(200,0,0,0));
        Paint paint = new Paint();
        paint.setColor(Color.rgb(255, 255, 255));
        paint.setTextSize(99);
        paint.setTypeface(Typeface.create("monospace", Typeface.BOLD));        paint.setAntiAlias(true);
        paint.setShadowLayer(4, 2, 2, Color.BLACK);
        //тексты
        canvas.drawText("Game Over", Info.screen_wight/2-paint.measureText("Game Over")/2,Info.screen_height/3,paint);
        paint.setColor(Color.rgb(193, 193, 193));
        paint.setTextSize(44);
        canvas.drawText(generalVar.death_description, Info.screen_wight/2-paint.measureText(generalVar.death_description)/2,Info.screen_height/3+150,paint);



        //кнопки
        canvas.drawRect(restart, paint);
        canvas.drawText("restart", Info.screen_wight/2-paint.measureText("restart")/2, Info.screen_height/2+10, paint);//небольшая ручная калибровка
        canvas.drawRect(toMenu, paint);
        canvas.drawText("menu", Info.screen_wight/2-paint.measureText("menu")/2, Info.screen_height/2+10+150, paint);
        if(generalVar.score>Info.getBestScore()){
            paint.setTextSize(66);
            paint.setColor(Color.rgb(255, 0, 0));
            canvas.drawText("NEW RECORD!", Info.screen_wight/2-paint.measureText("NEW RECORD!")/2, Info.screen_height/2+310, paint);
        }
    }

    public void saveRecord(){
        if(generalVar.score>Info.getBestScore()){
            Info.setBestScore(generalVar.score);
            Info.save();
        }
    }

//-~~~~~= Для MainActivity =~~~~~~-
    public void stopGame() {
        if (run != null) {
            run.stop();
            run = null;
        }
        Spy.write();
        Spy.clsDatabase();
        saveRecord();
    }
}