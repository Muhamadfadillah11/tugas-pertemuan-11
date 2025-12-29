package Tugaspertemuan11;
import java.io.*;
import java.util.*;

enum Status { TERSEDIA, DIPINJAM }

class Buku {
    String judul, pengarang;
    int tahun;
    Status status;

    public Buku(String j, String p, int t, Status s) {
        this.judul = j; this.pengarang = p; this.tahun = t; this.status = s;
    }

    @Override
    public String toString() {
        return judul + "," + pengarang + "," + tahun + "," + status;
    }
}

public class Latihan5 {
    static final String FILE_NAME = "perpustakaan.txt";

    public static void simpanBuku(Buku buku) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(buku.toString());
            bw.newLine();
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void cariBuku(String judulCari) {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            boolean ditemukan = false;
            while ((line = br.readLine()) != null) {
                if (line.toLowerCase().contains(judulCari.toLowerCase())) {
                    System.out.println("Ditemukan: " + line);
                    ditemukan = true;
                }
            }
            if (!ditemukan) System.out.println("Buku tidak ditemukan.");
        } catch (IOException e) { System.out.println("File belum ada."); }
    }

    public static void main(String[] args) {
        // Contoh penggunaan
        simpanBuku(new Buku("Java Dasar", "Budi", 2021, Status.TERSEDIA));
        simpanBuku(new Buku("Algoritma", "Andi", 2019, Status.DIPINJAM));
        
        System.out.println("--- Hasil Pencarian ---");
        cariBuku("Java");
    }
}