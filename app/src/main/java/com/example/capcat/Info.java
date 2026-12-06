package com.example.capcat;

import static com.example.capcat.Event.EventType;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.icu.util.Calendar;
import android.util.Log;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;

//Сохраняет переменные ЛЮБЫМИ СПОСОБАМИ
public class Info {
    public static SharedPreferences prefs;


//---------------НАЗНАЧАЕМЫЕ ПЕРЕМЕННЫЕ----------------
    public static Typeface comicFont;//шрифт
    public static float scale_x;//ему отдаст MainActivity
    public static float scale_y;//ему отдаст MainActivity
    public static boolean winter= false;
    public static byte percentsLoading = 0;


    //---------------ФИКСИРОВАНЫЕ ПЕРЕМЕННЫЕ----------------

    public static final String[] titres =
            {
            "author - DJigul",
            "painter - DJigul & HARXY",
            "font: Comic Relief by J. Davis (SIL OFL)",
            "thanks a lot MATVE1KA ﾂ ᵒᶠᶠᶜⁱᵃˡ",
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


    public static ArrayList<Achievement> achievements = new ArrayList<>(Arrays.asList(

            // new Achievement("Esports Player", "Tap the screen 1 time", EventType.nothing, 1, 1, false),
            new Achievement("Beginner", EventType.cup_catch, null, 1000, false),

            new Achievement("Gravity exists!", "Pour your first cup", EventType.spawn_puddle, 1, false),

            new Achievement("American Cat", EventType.cup_catch, Cups.cups[3], 100, false),

            new Achievement("Why?", EventType.cup_catch, Cups.cups[4], 1, true),

            new Achievement("Coffee Addict", EventType.cup_catch, Cups.cups[0], 1000, false),

            new Achievement("Cat-astrophe", "Pour 10 cups in one game", EventType.spawn_puddle, 10, true),

            new Achievement("404 Coffee Not Found", EventType.cup_missed, null, 404, false),

            new Achievement("Coffee Traitor", EventType.cup_catch, Cups.cups[4], 100, false),

            new Achievement("Catculator", "Score 6089 in 1 game", EventType.nothing, 1, true, () -> generalVar.score == 6089),

            new Achievement("Miss", "Miss 20 cups with Sans skin", EventType.cup_missed, null, 20, false, () -> Info.string_skin.equals("sans_skin")),

            new Achievement("Caffeine Overdose", "Reach 5000 caffeine", EventType.nothing, 1, true, () -> generalVar.caffeine >= 5000),

            new Achievement("Stack Overflow", "Catch Java cup when you have >4000 caffeine", EventType.cup_catch, Cups.cups[5], 1, true, () -> generalVar.caffeine > 4000),

            new Achievement("Tea Pervert", EventType.cup_catch, Cups.cups[4], 100, false),

            new Achievement("<3", "Catch 4 cups of Java with S. Chara skin", EventType.cup_catch, Cups.cups[5], 4, false, () -> Info.string_skin.equals("storyshift_chara_skin")),

            new Achievement("9 Lives? Nope.", "Die in <= 5 sec on Hard", EventType.nothing, 1, true, () -> Info.difficulty.equals("Hard") && generalVar.death && generalVar.time <= 5),

            new Achievement("Bad Time", "Miss 50 cups on Hard", EventType.cup_missed, null, 50, false, () -> Info.difficulty.equals("Hard")),

            new Achievement("Non-freezing", "Catch 60 cups in winter", EventType.cup_catch, null, 60, false, () -> Info.winter),

            new Achievement("Ho-Ho-Hot Coffee!", "Reach 3000 caffeine in winter", EventType.nothing, 1, true, () -> Info.winter && generalVar.caffeine >= 3000),

            new Achievement("Weirdmageddon", EventType.cup_catch, Cups.cups[4], 6, true),

            new Achievement("Floor is Lava", "Burn all lives in <= 15 sec", EventType.nothing, 1, true, () -> generalVar.lives <= 0 && generalVar.time <= 15),

            new Achievement("Express to Madness", EventType.cup_catch, Cups.cups[0], 100000, false),

            new Achievement("Not A Java Anymore", "Become a Kotliner", EventType.cup_missed, Cups.cups[5], 1, true),

            new Achievement("Easy!", EventType.cup_catch, null, -1, false)

    ));

    static ArrayList<Promo_Codes> promo_codes = new ArrayList<>();
    static ArrayList<skinObj> skins = new ArrayList<>();
    static skinObj current_skin = null;
    static String string_skin;
    static String[] unlocked_skins;
    public static String difficulty;
    protected static long best_score_easy, best_score_normal, best_score_hard;
    public static boolean musicEnabled, soundsEnabled = true;



    //Список чашек
    /*             0     "Espresso",
     *             1     "Latte"
     *             2     "Cappuccino"
     *             3     "Americano"
     *             4     "Green Tea"
     *             5     "Java"
     */

    public static void initSave(Context context) {//null вместо чашки - любая чашка
        //определяем время года
        shamanizeSeason();
        current_skin = null;
        promo_codes.clear();
        skins.clear();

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
        unlocked_skins=prefs.getString("unl_skins", "").split("/");
        for (Achievement achievement:achievements){
            achievement.progress=prefs.getInt(achievement.name, 0);
        }



//!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
//===================================================================
        Cash.loadBitmap(context.getResources());//оч важная строка
//-------------------------------------------------------------------
                //-=-=--Добавление Скинов--=-=-
//===================================================================


        //unlocked_skins нужно обязательно передавать в конце чтобы skinObj понял разблокирован он или нет
        skins.add(new skinObj("", "Classic Cat", 0, 0, null, true));
        skins.add(new skinObj("angel_skin","Angel", -13*8, 12*8, Cash.angel_skin, find_ach("<3"), unlocked_skins));
        skins.add(new skinObj("wounded_skin", "Wounded", -2*8, 0, Cash.wounded_skin, find_ach("Cat-astrophe"), unlocked_skins));
        skins.add(new skinObj("kitty_skin","Flora", -8*8, 10*8, Cash.kitty_skin, unlocked_skins));
        skins.add(new skinObj("sc_skin","Spidercat", 0, -1*8, Cash.spidercat_skin, unlocked_skins));
        skins.add(new skinObj("sans_skin","Sans", 1*8, 13*8,  Cash.sans_skin, find_ach("Bad Time"), unlocked_skins));
        skins.add(new skinObj("bakugo_skin","Bakugo", -6*8, -4*8, Cash.bakugo_skin, unlocked_skins));
        skins.add(new skinObj("shrek_skin","Shrek", 3*8, 13*8, Cash.shrek_skin, find_ach("Tea Pervert"), unlocked_skins));
        skins.add(new skinObj("dipper_skin","Dipper", 1*8, -4*8, Cash.dipper_skin, find_ach("Weirdmageddon"), unlocked_skins));
        skins.add(new skinObj("pomni_skin","Pomni", -8*8, -4*8, Cash.pomni_skin, unlocked_skins));
        skins.add(new skinObj("cap_skin", "Cat With Cap", 8*8, -5*8, Cash.cap_skin, unlocked_skins));
        skins.add(new skinObj("rumi_skin", "Rumi", 2*8, -3*8, Cash.rumi_skin, unlocked_skins));
        skins.add(new skinObj("storyshift_chara_skin", "Chara", 0, -2*8, Cash.s_chara_skin, find_ach("Express to Madness"), unlocked_skins));
        skins.add(new skinObj("tree_skin", "Christmas tree", -9*8, -7*8, Cash.tree_skin,find_ach("Non-freezing"), unlocked_skins));
        skins.add(new skinObj("snowman_skin", "Snowcat", -3*8, -2*8, Cash.snowman_skin, find_ach("Ho-Ho-Hot Coffee!"), unlocked_skins));
        skins.add(new skinObj("santa_skin","Santa", 1*8, -4*8, Cash.santa_skin, unlocked_skins));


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
        StringBuilder unl_sk = new StringBuilder();
        for(skinObj skin:skins){
            if(skin.isUnlock){
                unl_sk.append(skin.official_name).append("/");
            }
        }
        prefs.edit().putString("unl_skins", unl_sk.toString()).apply();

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
    private static Achievement find_ach(String name) {
        for (Achievement ach : achievements) {
            if (ach.name.equals(name)) return ach;
        }
        return null;
    }

    static void shamanizeSeason(){
        //я надеюсь ты будешь работать
        int month = Calendar.getInstance().get(Calendar.getInstance().MONTH);
        winter = month == Calendar.DECEMBER ||
                month == Calendar.JANUARY ||
                month == Calendar.FEBRUARY;
        //winter=false;//служебное
        mainColor=winter?
                Color.rgb(
                        214, 250, 255):
                Color.rgb(
                        240, 197, 155);
        secondColor=winter?
                Color.rgb(125, 171, 227):
                Color.rgb(219, 174, 125);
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
            case "unlSkins" -> () -> {
                for (skinObj skin : skins) {
                    skin.isUnlock = true;
                }
                save();
            };
            case "unlock_all" -> () -> {
                for (Achievement achievement:achievements){
                    achievement.progress=achievement.target_progress;
                }
                for (skinObj skin : skins) {
                    skin.isUnlock = true;
                }
                save();
            };
            default -> null;
        };
    }
    //служебные
    private static void write_skin(String name){
        current_skin=find_skin(name);
        if(current_skin!=null)current_skin.isUnlock=true;
        string_skin=name;
        save();
    }
    private static skinObj find_skin(String name){
        for (skinObj skin:skins){
            if(skin.official_name.equals(name))return skin;
        }
        return null;
    }

}
