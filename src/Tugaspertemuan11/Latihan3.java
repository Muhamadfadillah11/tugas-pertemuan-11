package Tugaspertemuan11;
import java.io.*;
import java.util.Scanner;

public class Latihan3 {
    public static void main(String[] args) {
        String namaTertinggi = "";
        int nilaiTertinggi = -1;

        try (BufferedReader reader = new BufferedReader(new FileReader("nilai.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                String nama = data[0];
                int nilai = Integer.parseInt(data[1].trim());

                if (nilai > nilaiTertinggi) {
                    nilaiTertinggi = nilai;
                    namaTertinggi = nama;
                }
            }
            System.out.println("Mahasiswa nilai tertinggi: " + namaTertinggi + " (" + nilaiTertinggi + ")");
        } catch (IOException e) {
            System.out.println("Error: Pastikan file 'nilai.txt' tersedia.");
        }
    }
}