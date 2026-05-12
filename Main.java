
// --Main______________________
public class Main {
    public static void main (String args []){

        Elektronik laptop = new Elektronik("Laptop Asus", 8500000.0, 10, "Asus", 2);
        Elektronik hp = new Elektronik("HP Samsung", 3200000.0, 25, "Samsung", 1);
        Makanan indomie = new Makanan("Indomie Goreng", 3500.0, 100, "Mie Instan", "2026-04-30");
        Makanan roti = new Makanan("Roti Tawar", 8000.0, 50, "Roti", "2026-04-30");

        //-- Overloading - satu nama method untuk semua -------
        System.out.println("=== DAFTAR PRODUK ===");
        laptop.tampilInfo(); // versi Elektronik
        hp.tampilInfo(); // versi Elektronik
        indomie.tampilInfo(); // versi Makanan
        roti.tampilInfo(); // versi Makanan
    }
        //--Overloading hitungPajak()----------------------
        System.out.println("=== RINCIAN PAJAK ELEKTRONIK ===");

        
}