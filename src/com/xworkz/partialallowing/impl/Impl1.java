package com.xworkz.partialallowing.impl;

import com.xworkz.partialallowing.partial.Partial;

public abstract class Impl1 implements Partial {
     @Override
    public void display(){
         System.out.println("Make Business!!");
     }

     @Override
    public void Data(){
         System.out.println("Provide Data");
     }

}
