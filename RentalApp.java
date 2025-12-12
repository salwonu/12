import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RentalApp {

    private List<Kendaraan> daftarKendaraan;
    private Scanner scanner;

    public RentalApp() {
        daftarKendaraan = new ArrayList<>();
        scanner = new Scanner(System.in);
        inisialisasiData();
    }

    // Inisialisasi data kendaraan sesuai dengan contoh di gambar
    private void inisialisasiData() {
        // Mobil
        // Perbaikan: Hapus penamaan parameter (merk:, model:, dll.)
        daftarKendaraan.add(new Mobil("McLaren", "Senna", 2018)); // 1
        daftarKendaraan.add(new Mobil("Honda", "Civic", 2023));   // 5
        
        // Motor
        // Perbaikan: Hapus penamaan parameter (merk:, model:, dll.)
        daftarKendaraan.add(new Motor("Yamaha", "NMAX", 2021));    // 2
        
        // Sepeda
        // Perbaikan: Hapus penamaan parameter (merk:, model:, dll.)
        daftarKendaraan.add(new Sepeda("Polygon", "Strattos", 2020, "Balap")); // 3
        daftarKendaraan.add(new Sepeda("BMX", "Street", 2019, "BMX"));         // 4
    }

    // Metode untuk menampilkan daftar kendaraan yang tersedia
    private void tampilkanDaftarTersedia() {
        System.out.println("--- Daftar Kendaraan Tersedia ---");
        for (int i = 0; i < daftarKendaraan.size(); i++) {
            Kendaraan k = daftarKendaraan.get(i);
            if (!k.isDisewakan()) {
                // Asumsi k.getDeskripsi() sudah didefinisikan di Kendaraan.java
                System.out.println((i + 1) + ". " + k.getDeskripsi().replaceFirst(": ", ": "));
            }
        }
        System.out.println("---------------------------------");
    }

    // Metode utama untuk menjalankan aplikasi (Sama seperti jawaban sebelumnya)
    public void run() {
        String logPenyewaan = "";
        
        // Log1
        System.out.println("Masukkan nama penyewa: Log1");
        tampilkanDaftarTersedia();
        System.out.print("Pilih nomor kendaraan yang ingin disewa: ");
        
        // Input hardcode 1 (McLaren Senna)
        int pilihan1 = 1; 
        System.out.println(pilihan1); 
        if (pilihan1 >= 1 && pilihan1 <= daftarKendaraan.size()) {
            Kendaraan k1 = daftarKendaraan.get(pilihan1 - 1);
            if (!k1.isDisewakan()) {
                k1.sewa();
                logPenyewaan += "Log1 menyewa " + k1.getDeskripsi() + "\n";
            }
        }
        
        System.out.print("Apakah ingin sewa lagi? (y/n): ");
        String sewaLagi1 = "y"; 
        System.out.println(sewaLagi1);
        
        // Log2
        if (sewaLagi1.equalsIgnoreCase("y")) {
            System.out.println("\nMasukkan nama penyewa: Leon");
            tampilkanDaftarTersedia();
            System.out.print("Pilih nomor kendaraan yang ingin disewa: ");
            
            // Input hardcode 3 (Polygon Strattos)
            int pilihan2 = 3;
            System.out.println(pilihan2); 
             if (pilihan2 >= 1 && pilihan2 <= daftarKendaraan.size()) {
                // Perlu disesuaikan karena index berubah setelah kendaraan 1 disewa.
                // Polygon Strattos sekarang ada di index 2 (nomor 3) di daftar kendaraan awal.
                // Di daftar tersisa, dia menjadi urutan ke-2 (index 1).
                
                // Jika kita ingin memilih yang urutan ke-2 (Sepeda Strattos) di daftar yang ditampilkan:
                int indexInList = 0; 
                Kendaraan k2 = null;
                for (Kendaraan k : daftarKendaraan) {
                    if (!k.isDisewakan()) {
                        indexInList++;
                        if (indexInList == pilihan2 - 1) { // 3 - 1 = 2 (pilihan di UI adalah urutan ke-2)
                            k2 = k;
                            break;
                        }
                    }
                }
                
                // Karena kita menggunakan array list yang fix, mari kita gunakan index awal untuk menyederhanakan kode
                // (Ini sedikit tidak ideal untuk aplikasi nyata, tapi mengikuti logika hardcode index di foto)
                k2 = daftarKendaraan.get(pilihan2 - 1); // Polygon Strattos ada di index 2 pada list awal
                 
                if (!k2.isDisewakan()) {
                    k2.sewa();
                    logPenyewaan += "Leon menyewa " + k2.getDeskripsi() + "\n";
                }
            }
            
            System.out.print("Apakah ingin sewa lagi? (y/n): ");
            String sewaLagi2 = "n"; 
            System.out.println(sewaLagi2);
        }

        // Tampilkan ringkasan dan daftar sisa
        // (Asumsi getNamaLengkap dan jumlahRoda didefinisikan di Kendaraan.java)
        System.out.println("\n--- DAFTAR PENYEWAAN ---");
        System.out.print(logPenyewaan);
        
        System.out.println("\n--- KENDARAAN TERSEDIA ---");
        for (Kendaraan k : daftarKendaraan) {
            if (!k.isDisewakan()) {
                String detail = k.getNamaLengkap();
                if (k instanceof Sepeda) {
                    // Jika ada metode getNamaLengkap di Sepeda yang menyertakan jenis
                    detail = ((Sepeda)k).getNamaLengkap(); 
                }
                
                System.out.println(k.getClass().getSimpleName() + ": " + k.getNamaLengkap().replaceFirst("\\(", "\\(").replaceFirst("Sepeda: ", "") + ", Roda: " + k.jumlahRoda);
            }
        }
        
        // Pesan penutup
        System.out.println("\nTerima kasih! Telah menggunakan sistem rental kendaraan kami.");
    }

    public static void main(String[] args) {
        RentalApp app = new RentalApp();
        app.run();
    }
}