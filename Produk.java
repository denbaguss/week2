
public class Produk {
    private String nama; // hanya bisa diakses dalam class produk
    private double harga; // bisa diakses subclass meskipun beda package
    private int stok; // bisa diakses dari mana saja

    public Produk(String nama, String kategori, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public double hitungTotalHarga(int jumlahBeli) {
        return harga * jumlahBeli;
    }

    public void beli(int jumlahBeli) {
        if (jumlahBeli <= 0) {
            System.out.println("jumlah beli harus lebih dari 0");
            return;
        }
        if (jumlahBeli > stok) {
            System.out.println("stok " + nama + " tidak cukup, sisa stock " + stok);
            return;

        }
        stok -= jumlahBeli;
        System.out.println(
                "beli " + nama + " x " + jumlahBeli + " = Rp" + hitungTotalHarga(jumlahBeli) + " | sisa stok: " + stok);
    }

    public void tampilInfo() {
        // semua atribut bisa diakses di sini - kita masih di dalam class produk
        System.out.println("produk   :" + nama);
        System.out.println("harga    : Rp" + harga);
        System.out.println("stok     :" + stok);
        System.out.println("---------------");
    }
}
