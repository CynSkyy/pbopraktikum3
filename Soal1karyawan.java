
package Pertemuan3;

import java.util.Scanner;

public class Soal1karyawan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int id_karyawan;
        System.out.print("masukan nomor induk karyawan : ");
        id_karyawan = input.nextInt();
        input.nextLine();
        String Nama_karyawan;
        System.out.print("masukan nama karyawan : ");
        Nama_karyawan = input.nextLine();
        String alamat;
        System.out.print("masukan alamat karyawan : ");
        alamat = input.nextLine();
        String jabatan;
        System.out.print("masukan jabatan : ");
        jabatan = input.nextLine();
        int p1;
        System.out.print("masukan gaji pokok : ");
        p1 = input.nextInt();
        int p2;
        System.out.print("masukan tunjangan jabatan : ");
        p2 = input.nextInt();
        int p3;
        System.out.print("masukan tunjangan istri : ");
        p3 = input.nextInt();
        int p4;
        System.out.print("masukan tunjangan anak : ");
        p4 = input.nextInt();
        int total_gaji = p1 + p2 + p3 + p4;
        double pajak = 0.1 * (p1 + p2 + p4);
        double gaji_bersih = total_gaji - pajak;
        System.out.println("-------------------------------------");
        System.out.println("Nomor Induk Karyawan :" + id_karyawan);
        System.out.println("Nama Karyawan : " + Nama_karyawan);
        System.out.println("Alamat : " + alamat);
        System.out.println("Jabatan : " + jabatan);
        System.out.println("Gaji Pokok : " + p1);
        System.out.println("Tunjangan Jabatan : " + p2);
        System.out.println("Tunjangan Istri : " + p3);
        System.out.println("Tunjangan Anak : " + p4);
        System.out.println("TOTAL GAJI : " + total_gaji);
        System.out.println("Pajak Penghasilan : " + pajak);
        System.out.println("GAJI BERSIH  : " + gaji_bersih);
        
    }
}
