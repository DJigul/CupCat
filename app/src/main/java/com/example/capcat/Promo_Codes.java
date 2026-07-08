package com.example.capcat;


/*
 ----====СИСТЕМА ПРОМОКОДОВ=====----
 специально зашифрованая от любопытнах глаз
 ..так было бы если бы я умел шифровать код ;)
 */

//а если нормальным языком то она построенна так чтобы чз гитхаб нельзя было найти промокоды

public class Promo_Codes {
    public String type;
    public String promo;

    public Promo_Codes(String type, String promo){
        this.promo=promo;this.type=type;
    }
}