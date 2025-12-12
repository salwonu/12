public class Sepeda extends Kendaraan {
    // Atribut unik untuk Sepeda
    private String jenis; 

    // Konstruktor memanggil konstruktor kelas induk dan menambahkan atribut unik
    public Sepeda(String merk, String model, int tahunProduksi, String jenis) {
        // Sepeda selalu memiliki 2 roda
        super(merk, model, tahunProduksi, 2); 
        this.jenis = jenis;
    }
    
    // Override getDeskripsi() untuk menyertakan jenis sepeda
    @Override
    public String getDeskripsi() {
        return this.getClass().getSimpleName() + ": " +
               merk + " " + model + " (" + tahunProduksi + "), Jenis: " + jenis + ", Roda: " + jumlahRoda;
    }
    
    @Override
    public String getNamaLengkap() {
        return merk + " " + model + " (" + tahunProduksi + "), Jenis: " + jenis;
    }
}