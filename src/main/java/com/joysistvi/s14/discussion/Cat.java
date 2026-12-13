package com.joysistvi.s14.discussion;


// child / subclass
public class Cat extends Animal {

    String furColor;

    public Cat(String name, int ageInMonths, String furColor){
        super(name, ageInMonths);
        this.furColor = furColor;
    }
}
