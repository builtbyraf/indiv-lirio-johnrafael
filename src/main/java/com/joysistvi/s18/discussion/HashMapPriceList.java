package com.joysistvi.s18.discussion;

import java.util.HashMap;

public class HashMapPriceList {

    public static void main(String[] args) {
        HashMap<String, Double> priceList = new HashMap<>();
        priceList.put("Coffee", 120.00);
        priceList.put("Sandwich", 85.50);
        priceList.put("Bottled Water", 25.00);

        System.out.println(priceList.get("Bottled Water"));


        System.out.println(priceList.containsKey("Coffee"));
        System.out.println(priceList.containsValue(120.00));

        for(String item : priceList.keySet()){
            System.out.println("Product: " + item);
        }

        for(Double item : priceList.values()){
            System.out.println("Product: " + item);
        }

        //forEach() iwth a Lamda Expression
        priceList.forEach((item, price) -> {
            System.out.println(item + " : " + price);
        });

       // forEach() iwth a Lamda Expression
        priceList.forEach((item, price) -> {
            System.out.println(item + " : " + price);
        });



    }
}
