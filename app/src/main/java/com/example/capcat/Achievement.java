package com.example.capcat;


import java.util.ArrayList;
import java.util.function.BooleanSupplier;

//мой шедевр
public class Achievement {
    public String name, description;
    public int progress, target_progress = 0;
    Event.EventType eventType;
    cupObj cup;
    boolean inOneGame = false;
    BooleanSupplier  additional_condition = ()-> true;

    //для событий с чашками
    public Achievement(String name, Event.EventType eventType, cupObj cup, int target_progress, boolean inOneGame){
        this.name=name;
        String des_txt = target_progress+ (cup==null?" any cups":" cups of "+cup.name + (inOneGame?" in one game":""));
        this.description=switch(eventType){
            case cup_missed -> "Miss "+ des_txt;
            case cup_catch -> "Catch "+des_txt;
            default -> "error in the description of the achievement";
        };
        this.target_progress=target_progress;
        this.eventType=eventType;
        this.cup=cup;
        this.inOneGame=inOneGame;
    }
    public Achievement(String name,  String custom_description, Event.EventType eventType, cupObj cup, int target_progress, boolean inOneGame, BooleanSupplier additional_condition){
        this.name=name;
        this.target_progress=target_progress;
        this.eventType=eventType;
        this.cup=cup;
        this.additional_condition=additional_condition;
        description=custom_description;
        this.inOneGame=inOneGame;
    }
    public Achievement(String name, String custom_description, Event.EventType eventType, cupObj cup, int target_progress, boolean inOneGame){
        this.name=name;
        this.description=custom_description;
        this.target_progress=target_progress;
        this.eventType=eventType;
        this.cup=cup;
        this.inOneGame=inOneGame;
    }

    //для других событий
    public Achievement(String name, String description, Event.EventType eventType, int target_progress, boolean inOneGame){
        this.name=name;
        this.description=description;
        this.target_progress=target_progress;
        this.eventType=eventType;
        this.inOneGame=inOneGame;
    }
    public Achievement(String name, String description, Event.EventType eventType, int target_progress, boolean inOneGame, BooleanSupplier  additional_condition){
        this.name=name;
        this.description=description;
        this.target_progress=target_progress;
        this.eventType=eventType;
        this.additional_condition=additional_condition;
        this.inOneGame=inOneGame;
    }
    ArrayList<skinObj> skinObjs = new ArrayList<>();
    public void connect(skinObj skin){
        skinObjs.add(skin);
    }
}
