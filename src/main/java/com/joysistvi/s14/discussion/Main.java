package com.joysistvi.s14.discussion;

public class Main {

    public static void main(String[] args) {
        //Animal animal = new Animal();
        Cat cat = new Cat("Speed", 10, "Orange");
        cat.eat();
        cat.makeSound();
        System.out.println("Color: " + cat.furColor);
       // System.out.println();

        Dog dog = new Dog("Winter", 20);
        dog.eat();
        dog.makeSound();
        dog.swim();


    }
}
