package com.example.capcat;

import android.graphics.Bitmap;
//объект чашки

public class cupObj {
    public double chance;
    public Bitmap cupBitmap;
    int score;
    int coffee_easy;
    int coffee_normal;
    int coffee_hard;
    boolean ability_to_crash;
    String name;
    public boolean eaten = false;//для ачивок

    public cupObj(String name, Bitmap bitmap, double chance, int score, int coffee_easy, int coffee_normal, int coffee_hard, boolean ability_to_crash) {
        this.name = name;
        this.cupBitmap = bitmap;
        this.chance = chance;
        this.score = score;
        this.coffee_easy = coffee_easy;
        this.coffee_normal = coffee_normal;
        this.coffee_hard = coffee_hard;
        this.ability_to_crash = ability_to_crash;
    }
    public int getCoffee(){
        switch (Info.difficulty){
            case "Easy" -> {
                return coffee_easy;
            }
            case "Hard" -> {
                return coffee_hard;
            }
            default -> {
                return coffee_normal;
            }
        }
    }
}
