package com.example.capcat;
//и да я неграмотный и неправильно пишу эти названия кофе, КТО ВООБЩЕ ЗНАЕТ КАК ИХ ПИСАТЬ


public class Cups extends drawObj {
    public boolean spilled = false;

    cupObj selected_cup;
    ParticleManager particleManager;


    public static cupObj[] cups = {
                new cupObj("Espresso", null, 52.5+9, 100, 55, 44, 22, true),
                new cupObj("Latte", null, 15, 200, 100, 80, 40, true),
                new cupObj("Cappuccino", null, 12.91, 400, 170, 130, 70, true),
                new cupObj("Americano", null, 8, 300, 110, 90, 50, true),
                new cupObj("Green Tea", null, 2.45, -400, -200,-400, -800, false),
                new cupObj("Java", null, 0.099, 9999, 999,999, 999,false)
    };
    public static void initCups() {//создание чашек (обзий класс)
        for(cupObj cup:cups){
            switch (cup.name){
                case "Latte" -> cup.cupBitmap=Cash.latte;
                case "Cappuccino" -> cup.cupBitmap=Cash.capuchino;
                case "Americano" -> cup.cupBitmap=Cash.americano;
                case "Green Tea" -> cup.cupBitmap=Cash.tea;
                case "Java" -> cup.cupBitmap=Cash.java;
                default -> cup.cupBitmap=Cash.expresso;

            }
        }
    }

//-----------Старт------------
    public Cups(Game_Canvas c, ParticleManager particleManager) {
        this.selected_cup = getRandomCupObj();
        this.bitmap = selected_cup.cupBitmap;
        this.canvas = c;
        this.x = 44 + (Math.random()*(Info.screen_wight-300));//300 и 44 - ограничение чтобы не зашло в зону недосегаемости кота
        y=-32*10;
        this.angle = -90+Math.random()*180;
        this.particleManager = particleManager;
    }

    public void action(){
        SoundPlayer.play(SoundPlayer.cupCrunch);
        selected_cup.eaten=true;//чашку сожрали(
        Spy.reportEvent(new Event(Event.EventType.cup_catch,this.selected_cup));
        generalVar.caffeine+=selected_cup.getCoffee();
        generalVar.score+=selected_cup.score;
    }

    //----------Изменение позиции и взаимодействие-----------
    @Override
    public void update(){
        for (int i = 0; i < (Info.winter?2:1); i++) {
            particleManager.addParticles(x+(bitmap.getWidth()*Math.random()),y+(bitmap.getHeight()*Math.random()), Cash.steam, 1, 0, -1, (byte)(Info.winter?10:20));
        }

        y+=generalVar.cups_speed;
        if(angle<0) angle--;
        else angle++;
        if(y>generalVar.floor_y && selected_cup.ability_to_crash){//если чашка коснулась пола (этот кусок кода в 3-х местах бл@дь)
            Spy.reportEvent(new Event(Event.EventType.cup_missed, this.selected_cup));
            SoundPlayer.play((int)(Math.random()*2)==1?SoundPlayer.cupCrash1:SoundPlayer.cupCrash2);
            spilled=true;//прольём лужу
            particleManager.addParticles(x+(bitmap.getWidth()/2), y+(bitmap.getHeight()/2), bitmap, 60, (byte)25, (byte)10);
            //спавним осколки
            dead=true;//нахер эту чашку
        }
        else if (y > Info.screen_height + 100) {
            dead = true;
            Spy.reportEvent(new Event(Event.EventType.cup_missed, this.selected_cup));
        }
        canvas.addToObj(this);
    }

    protected cupObj getRandomCupObj() {
        double random = Math.random() * 100;  // 0.0 ... 99.999...
        double cumulative = 0;

        for (cupObj cup : cups) {
            cumulative += cup.chance;
            if (random < cumulative) {
                return cup;
            }
        }
        return cups[0];
    }
    public void spawnParticles(){//партиклы для съедения
        particleManager.addParticles(x+(bitmap.getWidth()/2), y+(bitmap.getHeight()/2), bitmap, 30, (byte)15, (byte)20);
    }




}