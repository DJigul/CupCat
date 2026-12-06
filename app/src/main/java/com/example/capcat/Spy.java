package com.example.capcat;

import java.util.ArrayList;

public class Spy {
    static ArrayList<Event> events = new ArrayList<>();

    public static void reportEvent(Event event){
        events.add(event);
    }

    public static void write(){
        events.add(new Event(Event.EventType.nothing));
        for (Achievement achievement:Info.achievements){
            if(achievement.progress!=achievement.target_progress) {
                if (achievement.inOneGame) achievement.progress = 0;

                for (Event event : events) {
                    if (event.type == achievement.eventType && (achievement.cup == null || event.cup == achievement.cup) && achievement.additional_condition.getAsBoolean()) {
                        if (achievement.progress < achievement.target_progress) achievement.progress++;
                        if (achievement.progress >= achievement.target_progress) uncockAllSkins(achievement);
                    }
                }
            }else{
                //на всякий
                uncockAllSkins(achievement);
            }
        }
        Info.save();
    }
    public static void uncockAllSkins(Achievement achievement){
        for(skinObj skin:achievement.skinObjs){
            skin.isUnlock=true;
        }
    }

    public static void clsDatabase(){
        events.clear();
    }

}
