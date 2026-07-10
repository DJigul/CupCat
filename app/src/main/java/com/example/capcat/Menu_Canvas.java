package com.example.capcat;

/*
*********************
* САМЫЙ кривой класс*
*********************
* */


import static android.view.MotionEvent.ACTION_MOVE;


import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;

import java.util.ArrayList;

public class Menu_Canvas extends View {
    public enum States { menu, settings, info, achievements}//состояния меню
    public States state = States.menu;//одно состояние меню
    protected double touchX;
    protected double touchY;
    public Paint brush = new Paint();
    ScrollPanel scroll_now = null;


    public boolean blocked = false;//нах#й всё блокируем если надо

    protected boolean life_finger = false;

    MenuBackgroundManager M_Background_Manager;

    //константы для отрисовки
    double middle_button_X;

    private Handler menuHandler;
    private Runnable menuLoop;

//кнопки
    public ArrayList<MenuButton> buttons = new ArrayList<>();


    //---------------Запуск------------------------
    public Menu_Canvas(Context context) {//остальная часть запуска находиться в onSizeChanged
        super(context);
        Cash.loadBitmap(getResources());//загрузка в кэш
        Info.initSave(getContext());
        MusicPlayer.init(getContext());
        SoundPlayer.init(getContext());
        Cups.initCups();//персональная загрузка чашек в кеш

        middle_button_X = Info.screen_wight / 2 - Cash.menu_button.getWidth() / 2;

        Info.comicFont = Typeface.createFromAsset(getContext().getAssets(), "fonts/ComicRelief-Regular.ttf");
        brush.setTextSize(44);
        brush.setTypeface(Info.comicFont);
        M_Background_Manager=new MenuBackgroundManager();

        menuHandler = new Handler(Looper.getMainLooper());
        menuLoop = new Runnable() {
            @Override
            public void run() {
                invalidate();
                menuHandler.postDelayed(this, 1000 / Info.fps);
            }
        };
        menuHandler.post(menuLoop);
    }




    //--------------Отрисовка списка-----------------
    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        canvas.save();
        canvas.scale(Info.scale_x, Info.scale_y);

        canvas.drawColor(Info.mainColor);//чтобы не было чёрного экрана если блокировка
        if(blocked)return;


        if(MusicPlayer.isQuiet() && MusicPlayer.enabled())MusicPlayer.setMusic(MusicPlayer.menu_music);


        buttons.clear();
        //--=---Обновления списка кофе на фоне
        M_Background_Manager.update(canvas);


        switch (state) {
    //-----------------Состояния------------------
            case achievements -> {
                brush.setTextSize(72);
                canvas.drawText("Achievements", getMiddleXText("Achievements"), 88, brush);
                brush.setTextSize(44);
                int scroll_height = Info.screen_height-300;
                if(scroll_now ==null)scroll_now=new ScrollPanel(100, 200, Info.screen_wight-100, scroll_height);
                canvas.save();
                canvas.clipRect(scroll_now.getRect());
                short number = 1;
                for (Achievement achievement:Info.achievements){
                    DrawAchievement da = new DrawAchievement();
                    da.draw(Info.screen_wight/2-da.wight/2, (230 * number)+scroll_now.offset, achievement, canvas);
                    number++;
                }
                scroll_now.max_scroll=number*230-scroll_height;
                canvas.restore();
                backButton();
            }
            case menu -> {
                M_Background_Manager.addObj();
                canvas.drawBitmap(Cash.logo, 0,0, brush);
                int but_y = Cash.logo.getHeight()+100;//лого рисуется на 0 поэтому мы просто отсупаем место он его высоты и всё
                buttons.add(new MenuButton(this, middle_button_X, but_y, "play",() -> {((MainActivity) getContext()).setGame();}));
                buttons.add(new MenuButton(this, middle_button_X, but_y+150, "settings", () -> {state = States.settings;}));
                buttons.add(new MenuButton(this, middle_button_X, but_y+300, "info", () -> {state = States.info;}));
                buttons.add(new MenuButton(this, middle_button_X, but_y+450, "achv", () -> state=States.achievements));
                brush.setTextSize(33);
                canvas.drawText("Game by DJigul; Best - " + Info.getBestScore() + " (" +Info.difficulty + ")", getMiddleXText("Game by DJigul; Best - " + Info.getBestScore() + " ("+Info.difficulty + ")"),Info.screen_height-44, brush);
            }
            case settings -> {
                brush.setTextSize(72);
                canvas.drawText("Settings", getMiddleXText("Settings"), 88, brush);
                brush.setTextSize(44);

                int y = 300;

            //Сложность
                drawSetting(y, canvas, "Difficulty", Info.difficulty.toString(), () -> {
                    Info.difficulty = Info.difficulty.equals("Normal") ? "Easy" :
                            Info.difficulty.equals("Easy") ? "Hard" : "Normal";
                    Info.save();
                });

            //Сброс
                y += 200;
                drawSetting(y, canvas, "Reset Game", "Reset", () -> {
                    Info.prefs.edit().clear().apply();
                    Info.initSave(((MainActivity) getContext()));
                    invalidate();
                });
            //Музыка
                y += 200;
                drawSetting(y, canvas, "Music", Info.musicEnabled ? "On" : "Off", () -> {
                    if (Info.musicEnabled) MusicPlayer.killMusic();
                    else MusicPlayer.resurrectMusic();
                });
            //Звуки
                y += 200;
                drawSetting(y, canvas, "Sounds", Info.soundsEnabled ? "On" : "Off", () -> Info.soundsEnabled=!Info.soundsEnabled);
            //Промокоды
                y += 200;
                drawSetting(y, canvas, "Promo Code", "Enter", () -> {
                    ((MainActivity) getContext()).showPromoDialog();
                });

                backButton();
            }
            case info -> {
                brush.setTextSize(72);
                canvas.drawText("Information", getMiddleXText("Information"), 88, brush);

                int y = 200;

                canvas.save();
                int scroll_height = 1200;
                if(scroll_now==null)scroll_now=new ScrollPanel(0, y-60, Info.screen_wight, scroll_height);
                canvas.clipRect(scroll_now.getRect());

                for (cupObj cup:Cups.cups){
                    canvas.drawBitmap(cup.cupBitmap, 10, y+scroll_now.offset, brush);
                    brush.setTextSize(60);
                    brush.setColor(Color.rgb(130, 84, 59));
                    canvas.drawText(cup.name, getMiddleXText(cup.name), y+brush.getTextSize()/2+scroll_now.offset, brush);
                    brush.setTextSize(33);
                    brush.setColor(Color.rgb(163, 134, 118));
                    canvas.drawText("Caffeine - " + cup.getCoffee(), getMiddleXText("Caffeine - "+cup.getCoffee()), y+40+brush.getTextSize()+scroll_now.offset, brush);
                    canvas.drawText("Chance - " + cup.chance + "%", getMiddleXText("Chance - " + cup.chance + "%"), y+40+brush.getTextSize()*2+scroll_now.offset, brush);
                    y+=cup.cupBitmap.getHeight()+70;
                }
                brush.setTextSize(33);
                brush.setColor(Color.GRAY);
                for (String titre:Info.titres) {
                    y += (int)brush.getTextSize()+10;
                    canvas.drawText(titre, getMiddleXText(titre), y+ scroll_now.offset, brush);
                }
                y+=50;
                this.scroll_now.max_scroll=y-scroll_height;
                canvas.restore();
                brush.setColor(Color.BLACK);
                //кнопка назад
                backButton();
            }

        }



    //==========Отрисовка кнопок============
        brush.setTextSize(44);
        for (MenuButton button : buttons) {
            canvas.drawBitmap(button.bitmap, (float)button.x, (float)button.y, brush);
            canvas.drawText(button.buttonText, (float)button.x + (float)Cash.menu_button.getWidth()/2-brush.measureText(button.buttonText)/2, (float)(button.y) + (float)Cash.menu_button.getHeight()/2 + 11, brush);
        }
        canvas.restore();
    }
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if(blocked)return true;

        life_finger=false;
        if (event.getAction() == MotionEvent.ACTION_DOWN || event.getAction()==ACTION_MOVE){
            if(event.getAction()==ACTION_MOVE)life_finger=true;
            touchX = event.getX()/Info.scale_x;
            touchY = event.getY()/Info.scale_y;

            for (MenuButton but:buttons){
                if(but.getHitbox().contains((int)touchX, (int) touchY) && !life_finger){
                    but.Action();
                    SoundPlayer.play(SoundPlayer.clickMouse);
                }
            }
            if(scroll_now!=null) {
                if (life_finger) {
                    if (scroll_now.getRect().contains((int) touchX, (int) touchY))scroll_now.writeScroll((int) touchY);
                } else scroll_now.old_y = -1;
            }
        }
        return true;
    }
    protected void backButton(){
        brush.setTextSize(44);
        buttons.add(new MenuButton(this, middle_button_X, Info.screen_height-Cash.menu_button.getHeight()*2, "To menu", () -> {
            scroll_now=null;
            state=States.menu;
        }));
    }
    protected int getMiddleXText(String txt){
        return (int)(Info.screen_wight/2-brush.measureText(txt)/2);
    }

    protected void drawSetting(int y, Canvas canvas, String txt, String txtBut, Runnable action){
        canvas.drawText(txt, getMiddleXText(txt), y, brush);
        buttons.add(new MenuButton(this, middle_button_X, y + 20,
                txtBut,
                action));
    }
}