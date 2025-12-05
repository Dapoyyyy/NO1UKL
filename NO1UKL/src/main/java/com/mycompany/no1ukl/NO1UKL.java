/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.no1ukl;

/**
 *
 * @author Asus
 */
import java.util.Scanner;
public class NO1UKL {

    


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah elemen Fibonacci: ");
        int n = input.nextInt();
        
        int a = 0, b = 1;
        int countGanjil = 0, countGenap = 0;
        
        System.out.println("Deret Fibonacci:");
        
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            
            // Hitung ganjil atau genap
            if (a % 2 == 0) {
                countGenap++;
            } else {
                countGanjil++;
            }
            
            // Rumus Fibonacci
            int c = a + b;
            a = b;
            b = c;
        }
        
        System.out.println("\nJumlah bilangan genap : " + countGenap);
        System.out.println("Jumlah bilangan ganjil: " + countGanjil);
    }
}
