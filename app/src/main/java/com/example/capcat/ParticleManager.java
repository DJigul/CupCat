package com.example.capcat;

import android.graphics.Bitmap;

import java.util.ArrayList;

public class ParticleManager {
    Game_Canvas canvas;
    protected ArrayList<Particle> particles = new ArrayList<>();
    public ParticleManager(Game_Canvas canvas){this.canvas = canvas;}
    public void addParticles(double x, double y, Bitmap bitmap, int quantity, byte max_speed, byte speed_vanishing){
        for (int i = 0; i < quantity; i++) {
            particles.add(new Particle(canvas, bitmap, x, y, max_speed, speed_vanishing));
        }
    }
    public void addParticles(double x, double y,
                     Bitmap bitmap, int quantity,
                             int dirX, int dirY, byte speed_vanishing){
        for (int i = 0; i < quantity; i++) {
            particles.add(new Particle(canvas, bitmap, x, y, (byte) dirX, (byte) dirY, speed_vanishing));
        }
    }
    public void update(){
        for(Particle particle:particles){
            particle.update();
        }
        particles.removeIf(Particle -> Particle.dead);
    }
}
