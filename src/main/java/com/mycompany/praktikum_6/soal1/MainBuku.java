/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.praktikum_6.soal1;

import java.util.Scanner;

/**
 *
 * @author Alghifari Ramadhan
 */
public class MainBuku {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Fiksi 1
        System.out.println("=== Buku Fiksi 1 ===");
        System.out.print("Masukkan Judul: ");
        String judulF1 = sc.nextLine();
        
        System.out.print("Masukkan Penulis: ");
        String penulisF1 = sc.nextLine();
        
        System.out.print("Masukkan Tahun Terbit: ");
        int tahunF1 = sc.nextInt();
        
        sc.nextLine();
        
        System.out.print("Masukkan Genre: ");
        String genre1 = sc.nextLine();
        
        Fiksi fiksi1 = new Fiksi(judulF1, penulisF1, tahunF1, genre1);
        
        // Fiksi 2
        System.out.println("\n=== Buku Fiksi 2 ===");
        System.out.print("Masukkan Judul: ");
        String judulF2 = sc.nextLine();
        
        System.out.print("Masukkan Penulis: ");
        String penulisF2 = sc.nextLine();
        
        System.out.print("Masukkan Tahun Terbit: ");
        int tahunF2 = sc.nextInt();
        
        sc.nextLine();
        
        System.out.print("Masukkan Genre: ");
        String genre2 = sc.nextLine();
        
        Fiksi fiksi2 = new Fiksi(judulF2, penulisF2, tahunF2, genre2);
        
        // NonFiksi 1
        System.out.println("\n=== Buku NonFiksi 1 ===");
        System.out.print("Masukkan Judul: ");
        String judulNF1 = sc.nextLine();
        
        System.out.print("Masukkan Penulis: ");
        String penulisNF1 = sc.nextLine();
        
        System.out.print("Masukkan Tahun Terbit: ");
        int tahunNF1 = sc.nextInt();
        
        sc.nextLine();
        
        System.out.print("Masukkan Kategori Ilmu: ");
        String kategori1 = sc.nextLine();
        
        NonFiksi nonfiksi1 = new NonFiksi(judulNF1, penulisNF1, tahunNF1, kategori1);
        
        // NonFiksi 2
        System.out.println("\n=== Buku NonFiksi 2 ===");
        System.out.print("Masukkan Judul: ");
        String judulNF2 = sc.nextLine();
        
        System.out.print("Masukkan Penulis: ");
        String penulisNF2 = sc.nextLine();
        
        System.out.print("Masukkan Tahun Terbit: ");
        int tahunNF2 = sc.nextInt();
        
        sc.nextLine();
        
        System.out.print("Masukkan Kategori Ilmu: ");
        String kategori2 = sc.nextLine();
        
        NonFiksi nonfiksi2 = new NonFiksi(judulNF2, penulisNF2, tahunNF2, kategori2);
        
        // Display Info
        System.out.println("\nFiksi 1");
        fiksi1.displayInformasi();
        
        System.out.println("\nFiksi 2");
        fiksi2.displayInformasi();
        
        System.out.println("\nNon Fiksi 1");
        nonfiksi1.displayInformasi();
        
        System.out.println("\nNon Fiksi 2");
        nonfiksi2.displayInformasi();
    }
}
