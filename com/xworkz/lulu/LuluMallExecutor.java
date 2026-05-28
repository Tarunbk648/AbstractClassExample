package com.xworkz.lulu;

import com.xworkz.lulu.impl.*;
import com.xworkz.lulu.lulumall.LuluMall;

public class LuluMallExecutor {
    public static void main(String[] args) {

        LuluMall lulu=  new PVR();
        lulu.doBusiness();

        LuluMall lulu1= new Sports();
        lulu1.doBusiness();

        LuluMall lulu2= new Zara();
        lulu2.doBusiness();

        LuluMall lulu3= new SNITCH();
        lulu3.doBusiness();

        LuluMall lulu4= new Imagine();
        lulu4.doBusiness();

        LuluMall lulu5= new SumsungExperienceStore();
        lulu5.doBusiness();

        LuluMall lulu6= new DaisoJapan();
        lulu6.doBusiness();

        LuluMall lulu7= new Soch();
        lulu7.doBusiness();

        LuluMall lulu8=new GoColors();
        lulu8.doBusiness();

        LuluMall lulu9=new ReebokStore();
        lulu9.doBusiness();

        LuluMall lulu10= new TheBearHouse();
        lulu10.doBusiness();
    }
}
