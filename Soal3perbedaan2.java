
package Pertemuan3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Soal3perbedaan2 { 
    public static void main(String[] args) throws IOException {
        BufferedReader buf = new BufferedReader(new InputStreamReader(System.in));
        String nama;
        int npm;
        
        System.out.print("masukan npm : ");
        npm = Integer.parseInt(buf.readLine());
        System.out.print("masukan nama : ");
        nama = buf.readLine();
        
        System.out.println("nama : " + nama);
        System.out.println("npm : " + npm);
        
    }
}
