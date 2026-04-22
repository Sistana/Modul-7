public class MainKue {
    public static void main(String[] args) {

        Kue[] daftarKue = new Kue[20];

        // 12 KuePesanan  (nama, harga/kg, berat kg)
        daftarKue[0]  = new KuePesanan("Lapis Legit",      85_000, 1.5);
        daftarKue[1]  = new KuePesanan("Bolu Pandan",      60_000, 1.2);
        daftarKue[2]  = new KuePesanan("Kue Lumpur",       55_000, 0.8);
        daftarKue[3]  = new KuePesanan("Nastar",           70_000, 1.0);
        daftarKue[4]  = new KuePesanan("Kue Putri Salju",  65_000, 1.3);
        daftarKue[5]  = new KuePesanan("Brownies Coklat",  75_000, 2.0);
        daftarKue[6]  = new KuePesanan("Kue Klepon",       45_000, 0.6);
        daftarKue[7]  = new KuePesanan("Kue Cubir",        50_000, 0.9);
        daftarKue[8]  = new KuePesanan("Kue Balok",        55_000, 1.1);
        daftarKue[9]  = new KuePesanan("Kue Bikang",       48_000, 0.7);
        daftarKue[10] = new KuePesanan("Kue Bingka",       52_000, 1.4);
        daftarKue[11] = new KuePesanan("Kue Wajik",        40_000, 0.5);

        // 8 KueJadi  (nama, harga/pcs, jumlah pcs)
        daftarKue[12] = new KueJadi("Kue Sus",        8_000, 10);
        daftarKue[13] = new KueJadi("Kue Leker",      5_000, 15);
        daftarKue[14] = new KueJadi("Kue Pancong",    6_000, 12);
        daftarKue[15] = new KueJadi("Kue Pukis",      7_000,  8);
        daftarKue[16] = new KueJadi("Donat Kentang", 10_000,  5);
        daftarKue[17] = new KueJadi("Croissant",     15_000,  6);
        daftarKue[18] = new KueJadi("Eclair",        12_000,  7);
        daftarKue[19] = new KueJadi("Mochi",          9_000, 20);

        // a. Tampilkan semua kue 
        System.out.println("==============================================");
        System.out.println("          DAFTAR SEMUA KUE (20 ITEM)          ");
        System.out.println("==============================================");
        for (int i = 0; i < daftarKue.length; i++) {
            System.out.printf("%2d. %s%n", i + 1, daftarKue[i]);
        }

        //  b. Total harga semua kue 
        double totalSemua = 0;
        for (Kue k : daftarKue) {
            totalSemua += k.hitungHarga();
        }
        System.out.println("\n──────────────────────────────────────────────");
        System.out.printf("TOTAL HARGA SEMUA KUE      : Rp %,.2f%n", totalSemua);
        System.out.println("──────────────────────────────────────────────");

        // c. KuePesanan: total harga & total berat
        double totalHargaPesanan = 0, totalBerat = 0;
        System.out.println("\n=====================================");
        System.out.println("          REKAP KUE PESANAN          ");
        System.out.println("=====================================");
        for (Kue k : daftarKue) {
            if (k instanceof KuePesanan kp) {
                totalHargaPesanan += kp.hitungHarga();
                totalBerat        += kp.getBerat();
            }
        }
        System.out.printf("  Total Berat KuePesanan     : %.2f kg%n",  totalBerat);
        System.out.printf("  Total Harga KuePesanan     : Rp %,.2f%n", totalHargaPesanan);

        // d. KueJadi: total harga & total jumlah 
        double totalHargaJadi = 0, totalJumlah = 0;
        System.out.println("\n================================");
        System.out.println("          REKAP KUE JADI          ");
        System.out.println("================================");
        for (Kue k : daftarKue) {
            if (k instanceof KueJadi kj) {
                totalHargaJadi += kj.hitungHarga();
                totalJumlah    += kj.getJumlah();
            }
        }
        System.out.printf("  Total Jumlah KueJadi       : %.0f pcs%n",  totalJumlah);
        System.out.printf("  Total Harga KueJadi        : Rp %,.2f%n", totalHargaJadi);

        // e. Kue dengan harga akhir terbesar
        Kue kueMax = daftarKue[0];
        for (Kue k : daftarKue) {
            if (k.hitungHarga() > kueMax.hitungHarga()) {
                kueMax = k;
            }
        }
        System.out.println("\n=================================================");
        System.out.println("          KUE DENGAN HARGA AKHIR TERBESAR          ");
        System.out.println("=================================================");
        System.out.printf("  %s%n", kueMax);
        System.out.println("=================================================");
    }
}