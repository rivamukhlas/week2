public class Main {
    public static void main (String args []){
        Produk p = new Produk("Baju", 10000, 5, "Pakaian");

        System.out.println(p.getNama());
        System.out.println(p.getHarga());

        p.setHarga(200000);

        System.out.println(p.getHarga());
    }
}
