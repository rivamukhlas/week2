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

    // // OVERRIDING tampilInfo() - versi Makanan
    @Override
    // // abstract + override adalah bentuk yang berbeda dengan wajib menggunakan method
    public void tampilInfo() {
        System.out.println("MAKANAN");

        System.out.println("Kategori :" + kategori);
        System.out.println("Kadaluwarsa : " +Kadaluwarsa());
        System.out.println("_________");
    }

    //OVERLOADING hitungDiskon()
    // Versi 1 - diskon otomatis jika beli >= 10
    public double hitungDiskon(int jumlahBeli) {
        if (jumlahBeli >= 10) 
            return hitungTotalHarga(jumlahBeli) * 0.05;
            return 0; 
        }
    
        // versi 2 - diskon dengan persentasr custom
        public double hitungDiskon(int jumlahBeli, double persenDiskon) {  
                return hitungTotalHarga(jumlahBeli) * (persenDiskon / 100);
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