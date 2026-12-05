package com.example.capcat;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

public class Cash {//занимается тем что не даёт телефону превратиться в печку

    static float image_multiplier = 8;
    static Bitmap//тк это статика никакой более заумной идеи придумать не могу (иначе будут баги с not_found)
            heart,
            broken_heart,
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
            spidercat_skin,
            sans_skin,
            bakugo_skin,
            pomni_skin,
            shrek_skin,
            dipper_skin,
            cap_skin,
            rumi_skin,
            s_chara_skin,
            snow,
            steam,
            tree_skin,
            snowman_skin,
            santa_skin;
    static boolean isLoaded = false;

    //----------Забор картинки в кэш-------------
    public static void loadBitmap(Resources res) {
        if(isLoaded)return;
        Bitmap original_expresso = BitmapFactory.decodeResource(res, R.drawable.expresso);
        expresso = Bitmap.createScaledBitmap(original_expresso, (int)(16 * image_multiplier), (int)(10 * image_multiplier), false);

        Bitmap original_tea = BitmapFactory.decodeResource(res, R.drawable.tea);
        tea = Bitmap.createScaledBitmap(original_tea, (int)(16 * image_multiplier), (int)(10 * image_multiplier), false);

        Bitmap original_latte = BitmapFactory.decodeResource(res, R.drawable.latte);
        latte = Bitmap.createScaledBitmap(original_latte, (int)(16 * image_multiplier), (int)(14 * image_multiplier), false);

        Bitmap original_capuchino = BitmapFactory.decodeResource(res, R.drawable.capuchino);
        capuchino = Bitmap.createScaledBitmap(original_capuchino, (int)(16 * image_multiplier), (int)(13 * image_multiplier), false);

        Bitmap original_americano = BitmapFactory.decodeResource(res, R.drawable.americano);
        americano = Bitmap.createScaledBitmap(original_americano, (int)(14 * image_multiplier), (int)(12 * image_multiplier), false);

        Bitmap original_java = BitmapFactory.decodeResource(res, R.drawable.java_logo);
        java = Bitmap.createScaledBitmap(original_java, (int)(33 * 5), (int)(44 * 5), false);

        Bitmap original_cat = BitmapFactory.decodeResource(res, R.drawable.main_cat);
        cat = Bitmap.createScaledBitmap(original_cat, (int)(44*image_multiplier), (int)(57*image_multiplier), false);

        Bitmap original_cat_sleepy = BitmapFactory.decodeResource(res, R.drawable.cat_sleepy);
        cat_sleepy = Bitmap.createScaledBitmap(original_cat_sleepy, (int)(44*image_multiplier), (int)(57*image_multiplier), false);

        Bitmap original_happy_cat = BitmapFactory.decodeResource(res, R.drawable.cat_happy);
        cat_happy = Bitmap.createScaledBitmap(original_happy_cat, (int)(44*image_multiplier), (int)(57*image_multiplier), false);

        Bitmap original_very_cat = BitmapFactory.decodeResource(res, R.drawable.cat_very_happy);
        cat_very_happy = Bitmap.createScaledBitmap(original_very_cat, (int)(44*image_multiplier), (int)(57*image_multiplier), false);

        Bitmap original_open_mouth_cat = BitmapFactory.decodeResource(res, R.drawable.cat_open_mouth);
        cat_open_mouth = Bitmap.createScaledBitmap(original_open_mouth_cat, (int)(44*image_multiplier), (int)(57*image_multiplier), false);

        Bitmap original_cat_shocked = BitmapFactory.decodeResource(res, R.drawable.cat_shocked);
        cat_shocked = Bitmap.createScaledBitmap(original_cat_shocked, (int)(44*image_multiplier), (int)(57*image_multiplier), false);

        Bitmap original_floor = BitmapFactory.decodeResource(res, R.drawable.floor);
        floor = Bitmap.createScaledBitmap(original_floor, Info.screen_wight, Info.screen_wight/4, false);

        Bitmap original_puddle = BitmapFactory.decodeResource(res, R.drawable.puddle);
        puddle = Bitmap.createScaledBitmap(original_puddle, (int)(32*image_multiplier), (int)(8*image_multiplier), false);

        Bitmap original_exp1 = BitmapFactory.decodeResource(res, R.drawable.explosion_frame1);
        explosion1 = Bitmap.createScaledBitmap(original_exp1, (int)(32*image_multiplier), (int)(32*image_multiplier), false);

        Bitmap original_exp2 = BitmapFactory.decodeResource(res, R.drawable.explosion_frame2);
        explosion2 = Bitmap.createScaledBitmap(original_exp2, (int)(32*image_multiplier), (int)(32*image_multiplier), false);

        Bitmap original_menu_button = BitmapFactory.decodeResource(res, Info.winter?R.drawable.menu_button_winter:R.drawable.menu_button);
        menu_button = Bitmap.createScaledBitmap(original_menu_button, (int)(32*image_multiplier), (int)(12*image_multiplier), false);

        Bitmap original_logo = BitmapFactory.decodeResource(res, Info.winter?R.drawable.logo_winter:R.drawable.logo);
        logo = Bitmap.createScaledBitmap(original_logo, Info.screen_wight, Info.screen_wight, false);

        Bitmap original_heart = BitmapFactory.decodeResource(res, R.drawable.heart);
        heart = Bitmap.createScaledBitmap(original_heart, (int)(9*image_multiplier), (int)(8*image_multiplier), false);

        Bitmap original_br_heart = BitmapFactory.decodeResource(res, R.drawable.broken_heart);
        broken_heart = Bitmap.createScaledBitmap(original_br_heart, (int)(11*image_multiplier), (int)(8*image_multiplier), false);

        Bitmap original_coin = BitmapFactory.decodeResource(res, R.drawable.coffee);
        coffee_bean = Bitmap.createScaledBitmap(original_coin, (int)(10*image_multiplier), (int)(10*image_multiplier), false);

        Bitmap original_angel = BitmapFactory.decodeResource(res, R.drawable.angel_skin);
        angel_skin = Bitmap.createScaledBitmap(original_angel, (int)(60*image_multiplier), (int)(39*image_multiplier), false);

        Bitmap original_wounded = BitmapFactory.decodeResource(res, R.drawable.wounded_skin);
        wounded_skin = Bitmap.createScaledBitmap(original_wounded, (int)(64*image_multiplier), (int)(64*image_multiplier), false);

        Bitmap original_kit = BitmapFactory.decodeResource(res, R.drawable.kitty_skin);
        kitty_skin = Bitmap.createScaledBitmap(original_kit, (int)(64*image_multiplier), (int)(64*image_multiplier), false);

        Bitmap original_sc = BitmapFactory.decodeResource(res, R.drawable.spidercat_skin);
        spidercat_skin = Bitmap.createScaledBitmap(original_sc, (int)(64*image_multiplier), (int)(64*image_multiplier), false);


        Bitmap original_sans = BitmapFactory.decodeResource(res, R.drawable.sans_skin);
        sans_skin = Bitmap.createScaledBitmap(original_sans, (int)(64*image_multiplier), (int)(64*image_multiplier), false);


        Bitmap original_bakugo = BitmapFactory.decodeResource(res, R.drawable.bakugo_skin);
        bakugo_skin = Bitmap.createScaledBitmap(original_bakugo, (int)(64*image_multiplier), (int)(64*image_multiplier), false);


        Bitmap original_dip = BitmapFactory.decodeResource(res, R.drawable.dipper_skin);
        dipper_skin = Bitmap.createScaledBitmap(original_dip, (int)(64*image_multiplier), (int)(64*image_multiplier), false);


        Bitmap original_pomni = BitmapFactory.decodeResource(res, R.drawable.pomni_skin);
        pomni_skin = Bitmap.createScaledBitmap(original_pomni, (int)(64*image_multiplier), (int)(64*image_multiplier), false);

        Bitmap original_shrek = BitmapFactory.decodeResource(res, R.drawable.shrek_skin);
        shrek_skin = Bitmap.createScaledBitmap(original_shrek, (int)(64*image_multiplier), (int)(64*image_multiplier), false);

        Bitmap original_cap = BitmapFactory.decodeResource(res, R.drawable.cap_skin);
        cap_skin = Bitmap.createScaledBitmap(original_cap, (int)(64*image_multiplier), (int)(64*image_multiplier), false);

        Bitmap original_rumi = BitmapFactory.decodeResource(res, R.drawable.rumi_skin);
        rumi_skin = Bitmap.createScaledBitmap(original_rumi, (int)(64*image_multiplier), (int)(64*image_multiplier), false);

        Bitmap original_chara = BitmapFactory.decodeResource(res, R.drawable.storyshift_chara_skin);
        s_chara_skin = Bitmap.createScaledBitmap(original_chara, (int)(64*image_multiplier), (int)(64*image_multiplier), false);

        Bitmap original_tree = BitmapFactory.decodeResource(res, R.drawable.tree);
        tree_skin = Bitmap.createScaledBitmap(original_tree, (int)(64*image_multiplier), (int)(64*image_multiplier), false);

        Bitmap original_snowman = BitmapFactory.decodeResource(res, R.drawable.snowman_skin);
        snowman_skin = Bitmap.createScaledBitmap(original_snowman, (int)(64*image_multiplier), (int)(64*image_multiplier), false);

        Bitmap original_santa = BitmapFactory.decodeResource(res, R.drawable.santa_skin);
        santa_skin = Bitmap.createScaledBitmap(original_santa, (int)(64*image_multiplier), (int)(64*image_multiplier), false);

        Bitmap original_snow = BitmapFactory.decodeResource(res, R.drawable.snow);
        snow = Bitmap.createScaledBitmap(original_snow, (int)(64*image_multiplier), (int)(64*image_multiplier), false);

        Bitmap original_steam = BitmapFactory.decodeResource(res, R.drawable.steam);
        steam = Bitmap.createScaledBitmap(original_steam, (int)(64*image_multiplier), (int)(64*image_multiplier), false);
        isLoaded=true;
    }
}