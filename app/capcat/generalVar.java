//коротко - ГЕНЕРАЛ
package com.example.capcat;

import java.util.ArrayList;

///класс хранящий ИЗМЕНЯЕМЫЕ переменные на 1 игровую ссесию
public class generalVar {

    ///BYTE
    public static byte lives;
    ///SHORT
    public static short cups_frequency, cups_speed;
    ///INTEGER
    public static int caffeine, max_cups_frequency;
    ///LONG
    public static long score, time;
    ///BOOLEAN
    public static boolean death, pause;
    ///STRING
    public static String death_description;
    ///FLOAT
    public static double floor_y;

    //при 'смерти' игрока очистить этот класс

    public static void set_all() {//переназначение всего
        lives=(byte)(Info.difficulty.equals("Normal")?2:Info.difficulty.equals("Hard")?1:4);
        cups_frequency = Info.start_cups_frequency;
        cups_speed = Info.difficulty.equals("Hard")?Info.start_HARD_cups_speed:Info.start_cups_speed;
        score = 0;
        death = false;
        death_description = "You're not meant to live...";
        caffeine=Info.difficulty.equals("Hard")?450:500;//9 секунд
        max_cups_frequency= Info.difficulty.equals("Hard")?Info.start_max_HARD_cups_frequency:Info.start_max_cups_frequency;
        time=0;
    }

}
