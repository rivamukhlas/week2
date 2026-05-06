class Elektronik extends Produk {
    private String merek;
    private int garansiTahun;
    private static final double PPN = 0.11;

    public Elektronik(String nama, String merek, double harga, int stok, String kategori, int garansiTahun) {
        super(nama, harga, stok, kategori);
        this.merek = merek;
        this.garansiTahun = garansiTahun;
    }

    public String getMerek() {
        return merek;
    }

    public int getGaransiTahun() {
        return garansiTahun;
    }

    // OVERRIDING tampilInfo() - versi Elektronik
    @Override
    public void tampilInfo() {
        System.out.println("ELEKTRONIK");
        System.out.println("Nama: " + getNama());
        // super.tampilInfo() akan menampilkan harga, stok, dan kategori
        System.out.println("Merek: " + merek);
        System.out.println("Garansi: " + garansiTahun + " Tahun");
        System.out.println("-----------");
    }
    // OVERRIDING hitungPajak()
    public void setGaransi(int garansi) {
        if (garansi > 0) {
            System.out.println("Masa Expired Tidak Boleh Negatif");
        } else {
            this.garansi = garansi;
        }
    }
}


