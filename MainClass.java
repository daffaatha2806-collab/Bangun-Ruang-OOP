package LiveCode;

import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jari-jari lingkaran: ");
        int radius = sc.nextInt();
        Lingkaran lingkaran = new Lingkaran(1);
        lingkaran.setRadius(radius);
        if (radius > 0) {
            System.out.println("Luas Lingkaran: " + lingkaran.hitungLuas());
            System.out.println("Keliling Lingkaran: " + lingkaran.hitungKeliling());
        }
        System.out.println();

    System.out.print("Masukkan sisi persegi: ");
    int sisi = sc.nextInt();
    Persegi persegi = new Persegi(1);
    persegi.setSisi(sisi);
    if (sisi > 0) {
        System.out.println("Luas Persegi: " + persegi.hitungLuas());
        System.out.println("Keliling Persegi: " + persegi.hitungKeliling());
    }
    System.out.println();

    System.out.print("Masukkan alas segitiga: ");
    int alas = sc.nextInt();
    System.out.print("Masukkan tinggi segitiga: ");
    int tinggi = sc.nextInt();
    Segitiga segitiga = new Segitiga(1, 1);
    segitiga.setAlas(alas);
    segitiga.setTinggi(tinggi);
    if (alas > 0 && tinggi > 0) {
        System.out.println("Luas Segitiga: " + segitiga.hitungLuas());
        System.out.println("Keliling Segitiga: " + segitiga.hitungKeliling());
    }
    sc.close();
    }

    
}
