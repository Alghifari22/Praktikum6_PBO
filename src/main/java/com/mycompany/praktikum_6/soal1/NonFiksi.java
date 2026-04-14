/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.praktikum_6.soal1;

/**
 *
 * @author Alghifari Ramadhan
 */
public class NonFiksi extends Buku {
    private String kategoriIlmu;

    public NonFiksi(String judul, String penulis, int tahunTerbit, String kategoriIlmu) {
        super(judul, penulis, tahunTerbit);
        this.kategoriIlmu = kategoriIlmu;
    }

    @Override
    public void displayInformasi() {
        System.out.println("Judul: " + getJudul());
        System.out.println("Penulis: " + getPenulis());
        System.out.println("Tahun terbit: " + getTahunTerbit());
        System.out.println("Kategori Ilmu: " + kategoriIlmu);
    }
}
