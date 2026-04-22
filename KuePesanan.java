public class KuePesanan extends Kue {
    private double berat;

    public KuePesanan(String nama, double harga, double berat) {
        super(nama, harga);
        this.berat = berat;
    }

    public double getBerat() { return berat; }

    @Override
    public double hitungHarga() {
        return harga * berat;
    }

    @Override
    public String toString() {
        return String.format("[KuePesanan ] Nama: %-18s | Berat: %5.2f kg | Harga Akhir: Rp %,.2f",
                nama, berat, hitungHarga());
    }
}
