package com.example.capcat;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

public class Cash {//занимается тем что не даёт телефону превратиться в печку

    static Bitmap//тк это статика никакой более заумной идеи придумать не могу (иначе будут баги с not_found)
            heart,
            expresso,
            capuchino,
            americano,
            latte,
            cat,
            cat_shocked,
            cat_happy,
            cat_very_happy,
            cat_sleepy,
            cat_open_mouth,
            floor,
            puddle,
            explosion1,
            explosion2,
            menu_button,
            logo,
            tea,
            java,
            coffee_bean,
            angel_skin,
            wounded_skin,
            kitty_skin,
            spidercat_skin;

    //----------Забор картинки в кэш-------------
    public static void loadBitmap(Resources res) {
        Bitmap original_expresso = BitmapFactory.decodeResource(res, R.drawable.expresso);
        expresso = Bitmap.createScaledBitmap(original_expresso, 16 * 8, 10 * 8, false);

        Bitmap original_tea = BitmapFactory.decodeResource(res, R.drawable.tea);
        tea = Bitmap.createScaledBitmap(original_tea, 16 * 8, 10 * 8, false);

        Bitmap original_latte = BitmapFactory.decodeResource(res, R.drawable.latte);
        latte = Bitmap.createScaledBitmap(original_latte, 16 * 8, 14 * 8, false);

        Bitmap original_capuchino = BitmapFactory.decodeResource(res, R.drawable.capuchino);
        capuchino = Bitmap.createScaledBitmap(original_capuchino, 16 * 8, 13 * 8, false);

        Bitmap original_americano = BitmapFactory.decodeResource(res, R.drawable.americano);
        americano = Bitmap.createScaledBitmap(original_americano, 14 * 8, 12 * 8, false);

        Bitmap original_java = BitmapFactory.decodeResource(res, R.drawable.java_logo);
        java = Bitmap.createScaledBitmap(original_java, 33 * 5, 44 * 5, false);

        Bitmap original_cat = BitmapFactory.decodeResource(res, R.drawable.main_cat);
        cat = Bitmap.createScaledBitmap(original_cat, 44*8, 57*8, false);

        Bitmap original_cat_sleepy = BitmapFactory.decodeResource(res, R.drawable.cat_sleepy);
        cat_sleepy = Bitmap.createScaledBitmap(original_cat_sleepy, 44*8, 57*8, false);

        Bitmap original_happy_cat = BitmapFactory.decodeResource(res, R.drawable.cat_happy);
        cat_happy = Bitmap.createScaledBitmap(original_happy_cat, 44*8, 57*8, false);

        Bitmap original_very_cat = BitmapFactory.decodeResource(res, R.drawable.cat_very_happy);
        cat_very_happy = Bitmap.createScaledBitmap(original_very_cat, 44*8, 57*8, false);

        Bitmap original_open_mouth_cat = BitmapFactory.decodeResource(res, R.drawable.cat_open_mouth);
        cat_open_mouth = Bitmap.createScaledBitmap(original_open_mouth_cat, 44*8, 57*8, false);

        Bitmap original_cat_shocked = BitmapFactory.decodeResource(res, R.drawable.cat_shocked);
        cat_shocked = Bitmap.createScaledBitmap(original_cat_shocked, 44*8, 57*8, false);

        Bitmap original_floor = BitmapFactory.decodeResource(res, R.drawable.floor);
        floor = Bitmap.createScaledBitmap(original_floor, Info.screen_wight, Info.screen_wight/4, false);

        Bitmap original_puddle = BitmapFactory.decodeResource(res, R.drawable.puddle);
        puddle = Bitmap.createScaledBitmap(original_puddle, 32*8, 8*8, false);

        Bitmap original_exp1 = BitmapFactory.decodeResource(res, R.drawable.explosion_frame1);
        explosion1 = Bitmap.createScaledBitmap(original_exp1, 32*8, 32*8, false);

        Bitmap original_exp2 = BitmapFactory.decodeResource(res, R.drawable.explosion_frame2);
        explosion2 = Bitmap.createScaledBitmap(original_exp2, 32*8, 32*8, false);

        Bitmap original_menu_button = BitmapFactory.decodeResource(res, R.drawable.menu_button);
        menu_button = Bitmap.createScaledBitmap(original_menu_button, 64*4, 24*4, false);

        Bitmap original_logo = BitmapFactory.decodeResource(res, R.drawable.logo);
        logo = Bitmap.createScaledBitmap(original_logo, Info.screen_wight, Info.screen_wight, false);

        Bitmap original_heart = BitmapFactory.decodeResource(res, R.drawable.heart);
        heart = Bitmap.createScaledBitmap(original_heart, 9*8, 8*8, false);

        Bitmap original_coin = BitmapFactory.decodeResource(res, R.drawable.coffee);
        coffee_bean = Bitmap.createScaledBitmap(original_coin, 10*8, 10*8, false);

        Bitmap original_angel = BitmapFactory.decodeResource(res, R.drawable.angel_skin);
        angel_skin = Bitmap.createScaledBitmap(original_angel, 60*8, 39*8, false);

        Bitmap original_wounded = BitmapFactory.decodeResource(res, R.drawable.wounded_skin);
        wounded_skin = Bitmap.createScaledBitmap(original_wounded, 64*8, 64*8, false);

        Bitmap original_kit = BitmapFactory.decodeResource(res, R.drawable.kitty_skin);
        kitty_skin = Bitmap.createScaledBitmap(original_kit, 64*8, 64*8, false);

        Bitmap original_sc = BitmapFactory.decodeResource(res, R.drawable.spidercat_skin);
        spidercat_skin = Bitmap.createScaledBitmap(original_sc, 64*8, 64*8, false);

    }
}
