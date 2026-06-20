package com.xworkz.partialallowing;

import com.xworkz.partialallowing.impl.Impl2;
import com.xworkz.partialallowing.partial.Partial;

public class PartialAllowingExecutor {
    public static void main(String[] args) {
        Impl2 impl2= new Impl2();
        impl2.doBusiness();
        impl2.Data();
        impl2.display();
    }
}
