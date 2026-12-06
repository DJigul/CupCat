package com.example.capcat;

import android.content.Context;
import android.media.MediaPlayer;

public class MusicPlayer {

    public static MediaPlayer menu_music;
    public static MediaPlayer game_music;
    public static MediaPlayer dead_music;


    private static MediaPlayer current;
    public static void init(Context context){
        menu_music = MediaPlayer.create(context, Info.winter?R.raw.java_winter:R.raw.java);
        menu_music.setLooping(true);
        game_music = MediaPlayer.create(context, Info.winter?R.raw.winter_game_melody:R.raw.game_music);
        game_music.setLooping(true);
        dead_music = MediaPlayer.create(context, Info.winter?R.raw.dead_winter:R.raw.dead_melody);
        dead_music.setLooping(false);
    }
    public static void setMusic(MediaPlayer current_music){
        if(current != null){
            current.pause();
            current.seekTo(0);
        }
        current = current_music;
        if(current != null) current.start();
    }
    public static void stopMusic(){setMusic(null);}
    public static boolean isQuiet(){
        if(current==null)return true;
        else return false;
    }
    public static void killMusic(){
        Info.musicEnabled=false;
        Info.save();
        stopMusic();
    }
    public static void resurrectMusic(){
        Info.musicEnabled=true;
        Info.save();
    }
    public static boolean enabled(){
        return Info.musicEnabled;
    }
}
