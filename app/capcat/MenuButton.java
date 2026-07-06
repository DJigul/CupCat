package com.example.capcat;

public class MenuButton extends drawObj {
    public String buttonText;
    private Runnable action;  // просто действие, никаких States

    public MenuButton(Menu_Canvas menu_canvas, double x, double y, String text, Runnable action) {
        this.menu_canvas = menu_canvas;
        this.x = x;
        this.y = y;
        this.bitmap = Cash.menu_button;
        this.buttonText = text;
        this.action = action;
    }

    public void Action() {
        action.run();
    }
}