//package berbeda, bukan subclass class main

public class Main {

    public static void main(String[] args) {
        Produk p = new Produk("Indomie Goreng", 3500, 100, "Makanan");
        

       System.out.println(p.getNama());
       System.out.println(p.getHarga());

       p.setHarga(20000);

       System.out.println(p.getHarga());
    
    }
    
}
