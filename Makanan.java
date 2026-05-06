//__ Superclass______________________

// ___ Subclass 1: Elekrtonik ______________________

// ___ Subclass 2: Makanan ______________________
class Makanan extends Produk {
    private String Produk;
    private String kategori;

    public Makanan(String nama, double harga, int stok, String kategori, String kadaluwarsa) {
        super(nama, harga, stok);
        this.kadaluwarsa = kadaluwarsa;
        this.kategori = kategori;
    }

    public String getKadaluwarsa() {
        return kadaluwarsa;
    }

    public String getKategori() {
        return kategori;
    }
    

    @Override
    public void tampilInfo() {
        System.out.println("Makanan");
        super.tampilInfo();
        System.out.println("Masa Expired: " + expired + " hari");
    }

    public void setExpired(int expired) {
        if (expired > 0) {
            System.out.println("Masa Expired Tidak Boleh Negatif");
        } else {
            this.expired = expired;
        }
    }

    public void setExpired(int expired, String type) {
        if (type.equals("Nasi")) {
            if (expired > 4) {
                System.out.println("Masa Expired Tidak Boleh Negatif");
            } else {
                this.expired = expired;
            }
        } else {
            if (expired < 2) {
                System.out.println("Masa Expired Tidak Boleh Negatif");
            } else {
                this.expired = expired;
            }
        }
    }


}