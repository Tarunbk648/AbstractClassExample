package com.xworkz.atm.impl;

import com.xworkz.atm.card.Card;

public class KarnatakaBank implements Card {
    @Override
    public void swipe() {
        System.out.println("Karnataka Bank Card is swiped!!!");
    }
}
