package com.xworkz.atm.impl;

import com.xworkz.atm.card.Card;

public class BoBBank implements Card {


    @Override
    public void swipe() {
        System.out.println("Bob Bank Card is swiped!!!!!!");
    }
}
