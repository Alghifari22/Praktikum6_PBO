/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.praktikum_6.soal2;

/**
 *
 * @author Alghifari Ramadhan
 */
public class Food extends MenuItem {
    public Food(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculatePrice() {
        return price;
    }
    
    public String toString(){
        return "Nama makanan: " + name + "\nHarga: " + calculatePrice();
    }
    
}
