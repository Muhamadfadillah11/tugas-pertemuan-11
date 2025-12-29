package Tugaspertemuan11;
import java.util.ArrayList;

public class Latihan1 {
    public static void main(String[] args) {
        ArrayList<String> listString = new ArrayList<>();
        listString.add("10");
        listString.add("25");
        listString.add("50");

        ArrayList<Integer> listInteger = new ArrayList<>();
        for (String s : listString) {
            // Mengonversi String ke Integer menggunakan Wrapper Class
            listInteger.add(Integer.valueOf(s));
        }

        System.out.println("Hasil Konversi: " + listInteger);
    }
}