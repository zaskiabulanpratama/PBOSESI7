import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Scanner;

// Interface
interface Aktivitas {
    void tampilkanInfo();
}

// Abstract class
abstract class Orang implements Aktivitas {
    private String nama;
    private String alamat;

    public Orang(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
    }

    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public abstract String getRole();
}

// Inheritance dari class Orang
class Mahasiswa extends Orang {
    private String nim;
    private String jurusan;

    public Mahasiswa(String nama, String alamat, String nim, String jurusan) {
        super(nama, alamat);
        this.nim = nim;
        this.jurusan = jurusan;
    }

    public String getNim() {
        return nim;
    }

    public String getJurusan() {
        return jurusan;
    }

    @Override
    public String getRole() {
        return "Mahasiswa";
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Role    : " + getRole());
        System.out.println("Nama    : " + getNama());
        System.out.println("Alamat  : " + getAlamat());
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
    }
}

class Dosen extends Orang {
    private String nidn;
    private String mataKuliah;

    public Dosen(String nama, String alamat, String nidn, String mataKuliah) {
        super(nama, alamat);
        this.nidn = nidn;
        this.mataKuliah = mataKuliah;
    }

    public String getNidn() {
        return nidn;
    }

    public String getMataKuliah() {
        return mataKuliah;
    }

    @Override
    public String getRole() {
        return "Dosen";
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Role        : " + getRole());
        System.out.println("Nama        : " + getNama());
        System.out.println("Alamat      : " + getAlamat());
        System.out.println("NIDN        : " + nidn);
        System.out.println("Mata Kuliah : " + mataKuliah);
    }
}

// Generic class
class DataGeneric<T> {
    private T data;

    public void setData(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }
}

public class ProjectJavaSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<Orang> daftarOrang = new ArrayList<>();
        ArrayDeque<String> antrianKonsultasi = new ArrayDeque<>();

        int pilihan;

        do {
            System.out.println("\n====================================");
            System.out.println("     APLIKASI DATA KAMPUS JAVA      ");
            System.out.println("====================================");
            System.out.println("1. Tambah Mahasiswa");
            System.out.println("2. Tambah Dosen");
            System.out.println("3. Tampilkan Semua Data");
            System.out.println("4. Tambah Antrian Konsultasi");
            System.out.println("5. Layani Antrian Konsultasi");
            System.out.println("6. Contoh Generic");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.println("\n=== TAMBAH MAHASISWA ===");
                    System.out.print("Nama mahasiswa: ");
                    String namaMhs = input.nextLine();

                    System.out.print("Alamat mahasiswa: ");
                    String alamatMhs = input.nextLine();

                    System.out.print("NIM mahasiswa: ");
                    String nim = input.nextLine();

                    System.out.print("Jurusan mahasiswa: ");
                    String jurusan = input.nextLine();

                    Mahasiswa mahasiswa = new Mahasiswa(namaMhs, alamatMhs, nim, jurusan);
                    daftarOrang.add(mahasiswa);

                    System.out.println("Data mahasiswa berhasil ditambahkan.");
                    break;

                case 2:
                    System.out.println("\n=== TAMBAH DOSEN ===");
                    System.out.print("Nama dosen: ");
                    String namaDosen = input.nextLine();

                    System.out.print("Alamat dosen: ");
                    String alamatDosen = input.nextLine();

                    System.out.print("NIDN dosen: ");
                    String nidn = input.nextLine();

                    System.out.print("Mata kuliah: ");
                    String mataKuliah = input.nextLine();

                    Dosen dosen = new Dosen(namaDosen, alamatDosen, nidn, mataKuliah);
                    daftarOrang.add(dosen);

                    System.out.println("Data dosen berhasil ditambahkan.");
                    break;

                case 3:
                    System.out.println("\n=== DATA KAMPUS ===");

                    if (daftarOrang.isEmpty()) {
                        System.out.println("Belum ada data.");
                    } else {
                        for (int i = 0; i < daftarOrang.size(); i++) {
                            System.out.println("\nData ke-" + (i + 1));

                            // Polimorfisme
                            Orang orang = daftarOrang.get(i);
                            orang.tampilkanInfo();
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n=== TAMBAH ANTRIAN KONSULTASI ===");
                    System.out.print("Masukkan nama mahasiswa: ");
                    String namaAntrian = input.nextLine();

                    antrianKonsultasi.add(namaAntrian);

                    System.out.println("Antrian berhasil ditambahkan.");
                    System.out.println("Daftar antrian sekarang: " + antrianKonsultasi);
                    break;

                case 5:
                    System.out.println("\n=== LAYANI ANTRIAN ===");

                    if (antrianKonsultasi.isEmpty()) {
                        System.out.println("Tidak ada antrian.");
                    } else {
                        String dilayani = antrianKonsultasi.poll();
                        System.out.println("Mahasiswa yang dilayani: " + dilayani);
                        System.out.println("Sisa antrian: " + antrianKonsultasi);
                    }
                    break;

                case 6:
                    System.out.println("\n=== CONTOH GENERIC ===");

                    DataGeneric<String> dataNama = new DataGeneric<>();
                    dataNama.setData("Contoh data String");

                    DataGeneric<Integer> dataAngka = new DataGeneric<>();
                    dataAngka.setData(100);

                    System.out.println("Data generic String  : " + dataNama.getData());
                    System.out.println("Data generic Integer : " + dataAngka.getData());
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
                    break;
            }

        } while (pilihan != 0);

        input.close();
    }
}
    

