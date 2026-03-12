/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author kensh
 */
public class ArraySatuDimensi {
    public static void main(String[] args) {

        String[] Nama = {"Lucky", "Kensha", "Anggun"};
        String[] Nim = {"312510482", "312510461", "312510045"};
        String[] Kelas = {"I253A", "I253A", "I253A"};
        int[] Nilai = {80, 85, 90};

        System.out.println("Data Nilai Mahasiswa");
        System.out.println("---------------------------");

        for(int i = 0; i < Nama.length; i++){
            System.out.println("Nama  : " + Nama[i]);
            System.out.println("NIM   : " + Nim[i]);
            System.out.println("Kelas : " + Kelas[i]);
            System.out.println("Nilai : " + Nilai[i]);
            System.out.println();
        }

    }
}
