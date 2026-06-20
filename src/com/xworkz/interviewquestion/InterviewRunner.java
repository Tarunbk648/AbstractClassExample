package com.xworkz.interviewquestion;

import com.xworkz.interviewquestion.child.Child;
import com.xworkz.interviewquestion.child.Child2;
import com.xworkz.interviewquestion.parent.Parent;
import com.xworkz.interviewquestion.parent1.Parent1;
import com.xworkz.interviewquestion.parent2.Parent2;

public class InterviewRunner {
    public static void main(String[] args) {
        Child child = new Child();
        Parent child1= new Child();
        Parent1 child2= new Child();

        child2.display();
        child1.display();
        child.display();
        Parent.jim();


        Parent2 parent2=new Child2();   //Abstract class
        Child2 child3= new Child2();    //Extended with abstract class ie Parent2
        child3.tarun();
        parent2.tarun();


        }
    }

