public class Motor extends Kendaraan {
    // Motor mewarisi atribut dari Kendaraan
    
    // Konstruktor memanggil konstruktor kelas induk
    public Motor(String merk, String model, int tahunProduksi) {
        // Motor selalu memiliki 2 roda
        super(merk, model, tahunProduksi, 2); 
    }
    
    // [Tambahan: Jika ada perilaku/atribut unik untuk Motor, bisa ditambahkan di sini]
}