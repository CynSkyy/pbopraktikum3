
package Pertemuan3;

import java.util.Scanner;

public class Soal4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double m;
        double v;
        double r;
        
        System.out.print("masukan nilai untuk m : ");
        m = input.nextDouble();
        System.out.print("masukan nilai untuk v : ");
        v = input.nextDouble();
        System.out.print("masukan nilai untuk r : ");
        r = input.nextDouble();
        double fc = m * (v * v) / r;
        
        System.out.println("hasil dari menghitung gaya sentripetal adalah : " + fc);
        
       
        
        
         
    }
}
