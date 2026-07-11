package com.example.capcat;

import android.os.Handler;
import android.os.Looper;

import java.util.ArrayList;

public class Runner {

    private Game_Canvas canvas;
    public Cat cat;//паблики потому что чз runner классы ищут другие классы
    public Skin skin;
    public Floor floor;
    public ParticleManager particles_Man;
    public ArrayList<Cups> cups = new ArrayList<>();
    public ArrayList<Puddle> puddles = new ArrayList<>();
    public ArrayList<Explosion> explosions = new ArrayList<>();
    short tick = 0;



    Handler handler;
    Runnable gameLoop;
    public Runner(Game_Canvas canvas) {
        this.canvas = canvas;
        this.cat = new Cat(canvas);
        this.floor = new Floor(canvas);
        this.particles_Man = new ParticleManager(canvas);
        if(Info.current_skin!=null)this.skin=new Skin(cat, canvas);
    }
    //игровой цикл
    public void start() {
        handler = new Handler(Looper.getMainLooper());
        gameLoop = new Runnable() {
            @Override
            public void run() {
                if(generalVar.death){//если игрок проиграл то останавливаем цикл
                    stop();
                    return;
                }
                canvas.clsObj();//очистка старых рисующихся объектов (те кому надо рисоваться добавяться в список)
                updateGame();
                canvas.invalidate();
                handler.postDelayed(this, 1000 / Info.fps);
            }
        };

        handler.post(gameLoop);  // запускаем цикл
    }

    public void stop(){handler.removeCallbacks(gameLoop);}//остановка цикла (тут потому что)

    //отвечает за обновление и расстановку всех объектов
    private void updateGame() {
        if(!generalVar.pause) {//пока игра не на паузе

            if(generalVar.caffeine>3000){
                if(!SoundPlayer.isPurring()){
                    SoundPlayer.startPurring();
                }
            }else{
                if(SoundPlayer.isPurring()){
                    SoundPlayer.stopPurring();
                }
            }

            if(MusicPlayer.isQuiet() && MusicPlayer.enabled())MusicPlayer.setMusic(MusicPlayer.game_music);
            if(tick%44==0)generalVar.time++;

            if (generalVar.lives <= 0) {//если кот "умирает" от чашки - ВАЖНО - на смерть от недостатка коффеина не работает
                if(MusicPlayer.enabled())MusicPlayer.setMusic(MusicPlayer.dead_music);
                SoundPlayer.stopPurring();
                generalVar.death = true;
                SoundPlayer.play(SoundPlayer.catMeow);
            }
            generalVar.score++;
            tick++;
            if (tick >= generalVar.cups_frequency) {
                cups.add(new Cups(canvas, particles_Man));
                tick = 0;
                //определение частоты следующей чашки
                generalVar.cups_frequency = (short) (Info.min_cups_frequency + Math.random() * generalVar.max_cups_frequency);

                if (generalVar.cups_speed < Info.max_cups_speed && generalVar.cups_frequency % 4 == 0)
                    generalVar.cups_speed++;
                if (generalVar.max_cups_frequency > 0 && generalVar.cups_speed % 4 == 0)
                    generalVar.max_cups_frequency--;
            }

            //обновление
            cat.update();
            if(Info.current_skin!=null)skin.update();
            floor.update();
            particles_Man.update();
            canvas.bar_draw.update();

            //обновление множественных объектов
            for (Cups cup : cups) {
                cup.update();
            }
            for (Puddle puddle : puddles) {
                puddle.update();
            }
            for (Explosion explosion : explosions) {
                explosion.update();
            }
            for (Puddle puddle : puddles) {
                if (puddle.getHitbox().intersect(cat.getLegsHitbox()) && puddle.transparency > 50) {
                    if (cat.dead_frames <= 0) {
                        Hearts.subtractLives(particles_Man);
                        cat.bitmap = cat.cat_shocked;
                        if (generalVar.lives > 0) cat.dead_frames = 44 * 2;
                        else generalVar.death_description = "You got burned by a puddle";
                    }
                }
            }
            //удаление
            for (Cups cup : cups) {
                if (!cup.dead && cat.getMouthHitbox().intersect(cup.getHitbox())) {
                    cup.dead = true;
                    cup.spawnParticles();//спавн партиклов
                    cup.action();//прибавление очков и кофеина сколько нужно
                } else if (cup.spilled) puddles.add(new Puddle(canvas, cup));
            }


            explosions.removeIf(explosion -> explosion.dead);
            cups.removeIf(cup -> cup.dead);


        }
        else{
            SoundPlayer.stopPurring();//останавливаем отдельно тк звуки не останавилваются ванильно
        }
    }

}
