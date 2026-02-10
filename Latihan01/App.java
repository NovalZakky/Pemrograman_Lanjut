package Latihan01;

import java.lang.Math;
import java.util.Scanner;

class bidangDuaDimensi {
    protected String nama;

    public bidangDuaDimensi(String nama){
        this.nama = nama;
    }
    public void info(){
        System.out.println("\nNama Bidang Dua Dimensi : " + this.nama);
    }
    public double luas(){
        return 0;
    }
}

class bujurSangkar extends bidangDuaDimensi {
    private double sisi;

    public bujurSangkar(double sisi){
        super("Bujur Sangkar");
        if (sisi > 0){
            this.sisi = sisi;
        }
        else {
            System.out.println("Sisi harus lebih dari 0");
        }
    }
    @Override
    public double luas(){
        return this.sisi * this.sisi;
    }
    public double getSisi(){
        return this.sisi;
    }
}

class Lingkaran extends bidangDuaDimensi {
    private double r;

    public Lingkaran(double r){
        super("Lingkaran");
        if (r > 0){
            this.r = r;
        }
        else {
            System.out.println("Jari - jari harus lebih dari 0");
        }
    }
    @Override
    public double luas(){
        return Math.PI * this.r * this.r;
    }
    public double getR(){
        return this.r;
    }
}

public class App {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        int pilihan = 0;

        do {
            System.out.println("\nPilih bidang dua dimensi yang ingin dibuat");
            System.out.println("1. Bujur Sangkar");
            System.out.println("2. Lingkaran");
            System.out.println("0. Keluar\n");
            System.out.print("Masukkan pilihan anda : ");
            pilihan = userInput.nextInt();
            switch (pilihan){
                case 1 :
                    bujurSangkar bujur_sangkar;
                    while (true){
                        System.out.printf("\nMasukkan sisi bujur sangkar : ");
                        double sisi = userInput.nextDouble();
                        bujur_sangkar = new bujurSangkar(sisi);
                        if (bujur_sangkar.getSisi() > 0){
                            break;
                        }
                    }
                    bujur_sangkar.info();
                    System.out.println("Luas bujur sangkar : " + bujur_sangkar.luas() + " cm2");
                break;
                case 2 :
                    Lingkaran lingkaran;
                    while (true){
                        System.out.printf("\nMasukkan jari - jari lingkaran : ");
                        double r = userInput.nextDouble();
                        lingkaran = new Lingkaran(r);
                        if (lingkaran.getR() > 0){
                            break;
                        }
                    }
                    lingkaran.info();
                    System.out.println("Luas lingkaran : " + lingkaran.luas() + " cm2");
                break;
                case 0 :
                    System.out.println("\nKeluar dari program");
                break;
                default :
                    System.out.println("\nPilihan tidak tersedia!");
            }
        } while (pilihan != 0);
    }
}
