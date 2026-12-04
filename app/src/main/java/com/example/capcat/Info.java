package com.example.capcat;

import static com.example.capcat.Event.EventType;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.icu.util.Calendar;
import android.util.Log;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

//Сохраняет переменные ЛЮБЫМИ СПОСОБАМИ
public class Info {
    public static SharedPreferences prefs;


//---------------НАЗНАЧАЕМЫЕ ПЕРЕМЕННЫЕ----------------
    public static Typeface comicFont;//шрифт
    public static float scale_x;//ему отдаст MainActivity
    public static float scale_y;//ему отдаст MainActivity
    public static boolean winter= false;

    //---------------ФИКСИРОВАНЫЕ ПЕРЕМЕННЫЕ----------------

    public static final String[] titres =
            {
            "author - DJigul",
            "painter - DJigul & HARXY",
            "font: Comic Relief by J. Davis (SIL OFL)",
            };

    public static int screen_wight = 720;
    public static int screen_height = 1600;
    public static final byte max_sounds_streams = 10;
    public static final byte fps = 44;
    public static final short start_cups_speed = 10;
    public static final short start_cups_frequency = 70;
    public static final short start_HARD_cups_speed = 20;
    public static final byte min_cups_frequency = 12;
    public static final int start_max_cups_frequency = 60;//максимальное возмодное время ожидания чашек
    public static final int start_max_HARD_cups_frequency = 20;
    public static final byte max_cups_speed = 45;
    public static final byte explosion_puddle_speed = 7;
    public static final int bar_max_caffeine = 3000;
    public static int mainColor = Color.argb(255, 240, 197, 155);//бежевый цвет - цвет кофе и цвет игры (использовался на коте тк ограниченная палитра)
    public static int secondColor = Color.argb(200,219, 174, 125);//ачивки и бар кофеина

    public static byte menuBackgroundCooldown = 11;

    //сохранения в файл


    public static ArrayList<Achievement> achievements= new ArrayList<>();
    static ArrayList<Promo_Codes> promo_codes = new ArrayList<>();
    static ArrayList<skinObj> skins = new ArrayList<>();
    static skinObj current_skin = null;
    static String string_skin;
    public static String difficulty;
    protected static long best_score_easy, best_score_normal, best_score_hard;
    public static boolean musicEnabled, soundsEnabled = true;



    //Список чашек (ну в роли коммента)
    /*            0     "Espresso",
     *             1     "Latte"
     *             2     "Cappuccino"
     *             3     "Americano"
     *             4     "Green Tea"
     *             5     "Java"
     */

    public static void initSave(Context context) {//null вместо чашки - любая чашка

    //==============================
    //   Определение времени года
    //==============================
        //я надеюсь ты будешь работать
        int month = Calendar.getInstance().get(Calendar.getInstance().MONTH);
        winter = month == Calendar.DECEMBER ||
                month == Calendar.JANUARY ||
                month == Calendar.FEBRUARY;
        //winter=false;
        mainColor=winter?
                Color.rgb(
                214, 250, 255):
                Color.rgb(
                        240, 197, 155);
        secondColor=winter?
                Color.rgb(125, 171, 227):
                Color.rgb(219, 174, 125);
/*
        ====================
         *Добавление ачивок
        ====================
*/
    //
        //achievements.add(new Achievement("Esports Player", "Tap the screen 1 time", EventType.nothing, 1, 1, false));
    //
        achievements.add(new Achievement("Beginner", EventType.cup_catch, null, 1000, false));
    //
        achievements.add(new Achievement("Gravity exists!", "Pour your first cup",EventType.spawn_puddle,  1, false));
    //
        achievements.add(new Achievement("American Cat",  EventType.cup_catch, Cups.cups[3], 100, false));
    //
        achievements.add(new Achievement("Why?", EventType.cup_catch, Cups.cups[4],  1, true));
    //
        achievements.add(new Achievement("Coffee Addict", EventType.cup_catch, Cups.cups[0],  1000, false));
    //
        achievements.add(new Achievement("Cat-astrophe", "Pour 10 cups in one game", EventType.spawn_puddle,  10, true));
    //
        achievements.add(new Achievement("404 Coffee Not Found", EventType.cup_missed, null,  404, false));
    //
        achievements.add(new Achievement("Coffee Traitor", EventType.cup_catch, Cups.cups[4],  100, false));

        achievements.add(new Achievement("Catculator", "Score 6089 in 1 game",EventType.nothing,  1, true , ()->generalVar.score==6089));
    //
        achievements.add(new Achievement("Miss", "Miss 20 cups with Sans skin", EventType.cup_missed,  null,20, false,  ()->Info.string_skin.equals("sans_skin")));
        //
        achievements.add(new Achievement("Caffeine Overdose", "Reach 5000 caffeine", EventType.nothing,  1, true, () -> generalVar.caffeine >= 5000));
    //
        achievements.add(new Achievement("Stack Overflow", "Catch Java cup when you have >4000 caffeine", EventType.cup_catch, Cups.cups[5], 1, true, () -> generalVar.caffeine > 4000));
    //
        achievements.add(new Achievement("Tea Pervert", EventType.cup_catch, Cups.cups[4],   100, false));
    //
        achievements.add(new Achievement("<3", "Catch 4 cups of Java with S. Chara skin", EventType.cup_catch, Cups.cups[5],  4, false, () -> Info.string_skin.equals("storyshift_chara_skin")));
    //
        achievements.add(new Achievement("Express to madness", EventType.cup_catch, Cups.cups[0],  100000, false));
    //
        achievements.add(new Achievement("Not A Java Anymore", "Become a Kotliner", EventType.cup_missed, Cups.cups[5], 1, true));
    //
        achievements.add(new Achievement("Easy!", EventType.cup_catch, null,  -1, false));


/*
        =====================
        Добавление промокодов
        =====================
 */

        try {
            InputStream is = context.getAssets().open("promocodes/promo_codes.DJigul");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("=");
                if (parts.length == 2) {
                    promo_codes.add(new Promo_Codes(parts[0], parts[1]));
                }
            }
            reader.close();
        }catch (Exception e){
            android.util.Log.d("Error_Info.class", "Don't found file!");

        }

        prefs = context.getSharedPreferences("capcat", Context.MODE_PRIVATE);
        string_skin = prefs.getString("skin", "null");
        difficulty = prefs.getString("diff", "Normal");
        best_score_easy = prefs.getLong("best_easy", 0);
        best_score_normal = prefs.getLong("best_normal", 0);
        best_score_hard = prefs.getLong("best_hard", 0);
        musicEnabled = prefs.getBoolean("music_enabling", true);
        soundsEnabled = prefs.getBoolean("sounds_enabling", true);
        for (Achievement achievement:achievements){
            achievement.progress=prefs.getInt(achievement.name, 0);
        }



//!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
//===================================================================
        Cash.loadBitmap(context.getResources());//оч важная строка
//-------------------------------------------------------------------
                //-=-=--Добавление Скинов--=-=-
//===================================================================

        skins.add(new skinObj("angel_skin", -13*8, 12*8, Cash.angel_skin));
        skins.add(new skinObj("wounded_skin", -2*8, 0, Cash.wounded_skin));
        skins.add(new skinObj("kitty_skin", -8*8, 10*8, Cash.kitty_skin));
        skins.add(new skinObj("sc_skin", 0, -1*8, Cash.spidercat_skin));
        skins.add(new skinObj("sans_skin", 1*8, 13*8, Cash.sans_skin));
        skins.add(new skinObj("bakugo_skin", -6*8, -4*8, Cash.bakugo_skin));
        skins.add(new skinObj("shrek_skin", 3*8, 13*8, Cash.shrek_skin));
        skins.add(new skinObj("dipper_skin", 1*8, -4*8, Cash.dipper_skin));
        skins.add(new skinObj("pomni_skin", -8*8, -4*8, Cash.pomni_skin));
        skins.add(new skinObj("cap_skin", 8*8, -5*8, Cash.cap_skin));
        skins.add(new skinObj("rumi_skin", 2*8, -3*8, Cash.rumi_skin));
        skins.add(new skinObj("storyshift_chara_skin", 0, -2*8, Cash.s_chara_skin));
        skins.add(new skinObj("tree_skin", -9*8, -7*8, Cash.tree_skin));
        if(!string_skin.equals("null")){
            current_skin=find_skin(string_skin);
        }
    }

    public static void save() {
        for (Achievement achievement:achievements){//запись достижений
            prefs.edit()
                    .putInt(achievement.name, achievement.progress)
                    .apply();
        }
        prefs.edit()//прочее
                .putString("diff", difficulty)
                .putLong("best_easy", best_score_easy)
                .putLong("best_normal", best_score_normal)
                .putLong("best_hard", best_score_hard)
                .putBoolean("music_enabling", musicEnabled)
                .putBoolean("sounds_enabling", soundsEnabled)
                .putString("skin", string_skin)
                .apply();
    }

    public static long getBestScore(){
        switch (difficulty){
            case "Hard" -> {
                return best_score_hard;
            }
            case "Easy" -> {
                return best_score_easy;
            }
            default -> {
                return best_score_normal;
            }
        }
    }
    public static void setBestScore(long score){
        switch (difficulty){
            case "Hard" -> best_score_hard=score;
            case "Easy" -> best_score_easy=score;
            default -> best_score_normal=score;
        }
    }
    public static Runnable activatePromo(String type){
        if (type.endsWith("_skin")) {
            return () -> write_skin(type);
        }
        return switch (type){
            case  "set_skin_null" -> () ->  write_skin("null");
            case "unlock_all" -> () -> {
                for (Achievement achievement:achievements){
                    achievement.progress=achievement.target_progress;
                }
                save();
            };
            default -> null;
        };
    }
    //служебные
    private static void write_skin(String name){
        current_skin=find_skin(name);
        string_skin=name;
        save();
    }
    private static skinObj find_skin(String name){
        for (skinObj skin:skins){
            if(skin.name.equals(name))return skin;
        }
        return null;
    }

}
