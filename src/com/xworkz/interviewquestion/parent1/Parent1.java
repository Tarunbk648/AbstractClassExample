package com.xworkz.interviewquestion.parent1;

import com.xworkz.interviewquestion.parent.Parent;

public interface Parent1 extends Parent {
    @Override
   default void display(){
       System.out.println("Default parent1 method");
   }
  static void jim(){
      System.out.println("Hii");
  }



}
