/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.praktikum_6.soal1;

/**
 *
 * @author Alghifari Ramadhan
 */
public class Fiksi extends Buku{
    private String genreCerita;
    
    public Fiksi(String judul, String penulis, int tahunTerbit, String genreCerita) {
        super(judul, penulis, tahunTerbit);
        this.genreCerita = genreCerita;
    }

    @Override
    public void displayInformasi() {
        System.out.println("Judul: " + getJudul());
        System.out.println("Penulis: " + getPenulis());
        System.out.println("Tahun terbit: " + getTahunTerbit());
        System.out.println("Genre: " + genreCerita);
    }
    
}
