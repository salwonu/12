public class Kendaraan {
    // Atribut umum
    protected String merk;
    protected String model;
    protected int tahunProduksi;
    protected int jumlahRoda;
    protected boolean isDisewakan;

    // Konstruktor
    public Kendaraan(String merk, String model, int tahunProduksi, int jumlahRoda) {
        this.merk = merk;
        this.model = model;
        this.tahunProduksi = tahunProduksi;
        this.jumlahRoda = jumlahRoda;
        this.isDisewakan = false; // Default: belum disewakan
    }

    // Metode untuk mendapatkan deskripsi kendaraan
    public String getDeskripsi() {
        return this.getClass().getSimpleName() + ": " +
               merk + " " + model + " (" + tahunProduksi + "), Roda: " + jumlahRoda;
    }

    // Metode untuk menandai kendaraan disewakan
    public void sewa() {
        if (!isDisewakan) {
            isDisewakan = true;
            System.out.println("Penyewaan berhasil!");
            System.out.println("Log: Menyewa " + getDeskripsi());
        } else {
            System.out.println("Log: Gagal! " + merk + " " + model + " sudah disewakan.");
        }
    }

    // Getter untuk status sewa
    public boolean isDisewakan() {
        return isDisewakan;
    }
    
    // Getter untuk deskripsi (digunakan di RentalApp)
    public String getNamaLengkap() {
        return merk + " " + model + " (" + tahunProduksi + ")";
    }
}