public class Mobil extends Kendaraan {
    // Mobil mewarisi atribut dari Kendaraan
    
    // Konstruktor memanggil konstruktor kelas induk
    public Mobil(String merk, String model, int tahunProduksi) {
        // Mobil selalu memiliki 4 roda (atau lebih, tapi untuk contoh ini kita tetapkan 4)
        super(merk, model, tahunProduksi, 4); 
    }
    
    // [Tambahan: Jika ada perilaku/atribut unik untuk Mobil, bisa ditambahkan di sini]
}