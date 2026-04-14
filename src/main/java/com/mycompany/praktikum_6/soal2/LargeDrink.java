/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.praktikum_6.soal2;

/**
 *
 * @author Alghifari Ramadhan
 */
public class LargeDrink extends Drink implements Upgradeable{
    public LargeDrink(String name, double price) {
        super(name, price);
    }

    @Override
    public String toString(){
        return super.toString();
    }
    
    @Override
    public void upgradePortion() {
        price = price + (price * 2.5/100);
    }
}
