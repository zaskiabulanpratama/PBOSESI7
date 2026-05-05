import java.util.ArrayDeque;
import java.util.ArrayList;

public class ContohCollection {
    public static void main(String[] args) {

        System.out.println("=== CONTOH ARRAYLIST ===");

        ArrayList<String> daftarMahasiswa = new ArrayList<>();

        daftarMahasiswa.add("Ferdi");
        daftarMahasiswa.add("Andi");
        daftarMahasiswa.add("Siti");
        daftarMahasiswa.add("Budi");

        System.out.println("Daftar mahasiswa:");
        for (String nama : daftarMahasiswa) {
            System.out.println("- " + nama);
        }

        System.out.println("\nMahasiswa pertama: " + daftarMahasiswa.get(0));

        daftarMahasiswa.remove("Andi");

        System.out.println("\nSetelah Andi dihapus:");
        for (String nama : daftarMahasiswa) {
            System.out.println("- " + nama);
        }


        System.out.println("\n=== CONTOH ARRAYDEQUE ===");

        ArrayDeque<String> antrian = new ArrayDeque<>();

        antrian.add("Pelanggan 1");
        antrian.add("Pelanggan 2");
        antrian.add("Pelanggan 3");

        System.out.println("Isi antrian:");
        System.out.println(antrian);

        System.out.println("\nData pertama yang dilayani: " + antrian.poll());

        System.out.println("Sisa antrian:");
        System.out.println(antrian);

        antrian.addFirst("Pelanggan Prioritas");

        System.out.println("\nSetelah menambah pelanggan prioritas:");
        System.out.println(antrian);
    }
}    

