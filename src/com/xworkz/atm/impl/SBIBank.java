package com.xworkz.atm.impl;

import com.xworkz.atm.card.Card;

public class SBIBank implements Card {

    @Override
    public void swipe() {
        System.out.println("SBI Bank Card is swiped!!!");
    }
}
