public abstract class Kue {
    protected String nama;
    protected double harga;

    public Kue(String nama, double harga) {
        this.nama  = nama;
        this.harga = harga;
    }

    public String getNama()  { return nama; }
    public double getHarga() { return harga; }

    public abstract double hitungHarga();

    @Override
    public String toString() {
        return String.format("Nama: %-20s | Harga Akhir: Rp %,.2f", nama, hitungHarga());
    }
}