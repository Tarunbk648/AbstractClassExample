package com.xworkz.atm;

import com.xworkz.atm.card.Card;
import com.xworkz.atm.impl.BoBBank;
import com.xworkz.atm.impl.KarnatakaBank;
import com.xworkz.atm.impl.SBIBank;

public class ATMExecutor {
    public static void main(String[] args) {
        Card card = new BoBBank();
        card.swipe();

        Card card1= new KarnatakaBank();
        card1.swipe();

        Card card2= new SBIBank();
        card2.swipe();
    }
}
