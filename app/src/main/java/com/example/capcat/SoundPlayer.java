package com.example.capcat;

import android.content.Context;
import android.media.SoundPool;

public class SoundPlayer {

    protected static SoundPool soundPool;

    protected static int purringID; //ID звука мурчания т.к. он может быть всего один
    protected static boolean isPurring = false;

    public static int cupCrash1,cupCrash2, catPurring, catMeow, cupCrunch, clickMouse;
    public static void init(Context context){
        soundPool = new SoundPool.Builder().setMaxStreams(Info.max_sounds_streams).build();

        cupCrash1 = soundPool.load(context, R.raw.crash1, 1);
        cupCrash2 = soundPool.load(context, R.raw.crash2, 1);
        catMeow   = soundPool.load(context, R.raw.cat_meow, 1);
        cupCrunch = soundPool.load(context, R.raw.crunch, 1);
        catPurring= soundPool.load(context, R.raw.cat_purring, 1);
        clickMouse= soundPool.load(context, R.raw.click, 1);
    }
    public static void play(int sound){
        // параметры: soundID, leftVolume, rightVolume, priority, loop, speed
        if(Info.soundsEnabled)soundPool.play(sound, 1f, 1f, 1, 0, 1f);
    }

    public static void startPurring(){
        purringID = soundPool.play(catPurring, 2f, 2f, 2, -1, 1f);
        isPurring=true;
    }
    public static boolean isPurring(){
        return isPurring;
    }

    public static void stopPurring(){
        soundPool.stop(purringID);
        isPurring=false;
    }
}
