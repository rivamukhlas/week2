public class Makanan extends Produk {
    private int expired;
    public Makanan(String nama, double harga, int stok, String kategori, int expired) {
        super(nama, harga, stok, kategori);
        this.expired = expired;
    }

    public void tampilData() {
        super.tampilInfo();
        System.out.println("Expired     : " + expired + " hari");
    }

    public void setExpired(int expired) {
        if (expired > 0) {
            System.out.println("Masa Expired Tidak Boleh Negatif");
        } else {
            this.expired = expired;
        }
    }
}
