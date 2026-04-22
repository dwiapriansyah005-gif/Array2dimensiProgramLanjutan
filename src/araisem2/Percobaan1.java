/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package araisem2;

import javax.swing.*;

/**
 *
 * @author macbookairm12020
 */
public class Percobaan1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        int data[][] = {{4, 6, 4, 2, 8, 4, 2, 10}, {4, 6, 4, 2, 8, 4, 2, 10}};

        for (int a = 0; a < data.length; a++) {
            for (int b = 0; b < data[0].length; b++) {
                System.out.print(data[a][b] + " ");
            }
            System.out.print("\n");
        }
        //Mencari rata-rata
        int total = 0;
        int jumlah = 0;

        for (int baris = 0; baris < data.length; baris++) {
            for (int kolom = 0; kolom < data[0].length; kolom++) {

                total += data[baris][kolom];
                jumlah++;
            }
        }
        double ratarata = (double) total / jumlah;

        System.out.println("Total= " + total);
        System.out.println("Jumlah= " + jumlah);
        System.out.println("Rata-Rata= " + ratarata);
        
       //menjumlah semua index ganjil
        int jumlahganjil = 0;

        for (int a = 0; a < data.length; a++) {
            for (int b = 0; b < data[0].length; b++) {
                if (b % 2 != 0) {
                    jumlahganjil += data[a][b];
                }
            }

        }
        System.out.println("\nSum Ganjil= " + jumlahganjil);


        

        
    }
}
