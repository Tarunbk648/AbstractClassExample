package com.xworkz.interviewquestion.parent;

import com.xworkz.interviewquestion.parent1.Parent1;

public interface Parent {


    default  void display(){
        System.out.println("Default method");
    }

    static void jim(){
        System.out.println("Proveeeee");
    }


}
