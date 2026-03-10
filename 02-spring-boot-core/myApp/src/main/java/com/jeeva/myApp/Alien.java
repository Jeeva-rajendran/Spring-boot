package com.jeeva.myApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

// Now this component means spring will takes care of this class it will only creates the object
@Component
public class Alien {

    @Autowired  // Field injection
    @Qualifier("laptop")  // To select which class object to inject
    private Computer com;

//    public Alien(Laptop laptop){
//        this.laptop = laptop;       // Constructor injection
//    }
//    @Autowired
//    public void setLaptop(Laptop laptop){
//        this.laptop = laptop;
//    }
    public void build(){

        com.compile();

        System.out.println("Working on Awesome Project");
    }
}
