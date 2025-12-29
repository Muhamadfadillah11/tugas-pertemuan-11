package Tugaspertemuan11;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Latihan4 {
    public static void catatLog(String pesan) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("log.txt", true))) {
            String waktu = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            writer.write("[" + waktu + "] " + pesan);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        catatLog("Program dijalankan");
        catatLog("User melakukan login");
        System.out.println("Log berhasil dicatat ke log.txt");
    }
}
