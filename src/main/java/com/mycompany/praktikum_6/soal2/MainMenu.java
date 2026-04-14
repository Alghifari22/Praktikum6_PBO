/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.praktikum_6.soal2;

/**
 *
 * @author Alghifari Ramadhan
 */
public class MainMenu {
    public static void main(String[] args) {
        Food food = new Food("Krabby Patty", 1.25);
        Drink drink = new Drink("Kelp Shake", 2.00);
        LargeFood lf = new LargeFood("Krusty Krab Pizza", 2.00);
        LargeDrink ld = new LargeDrink("Seafoam Soda", 1.00);
        
        // Food
        System.out.println("\n=== Food ===");
        System.out.println(food.toString());
        
        // Drink
        System.out.println("\n=== Drink ===");
        System.out.println(drink.toString());
        
        // Large Food
        System.out.println("\n=== Large Food ===");
        lf.upgradePortion();
        System.out.println(lf.toString());
    
        // Large Drink
        System.out.println("\n=== Large Drink ===");
        ld.upgradePortion();
        System.out.println(ld.toString());
    }
}
