package latihan;

public class No4 {

    double harga;
    int jumlah;
    double diskon;

    // Jika hanya harga barang
    public No4(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    // Jika harga dan jumlah
    public No4(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    // Jika semua data lengkap
    public No4(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    double totalBayar() {
        double total = harga * jumlah;
        return total - (total * diskon / 100);
    }

    public static void main(String[] args) {
        No4 k1 = new No4(10000);
        No4 k2 = new No4(10000, 3);
        No4 k3 = new No4(10000, 3, 10);

        System.out.println("Total 1 : " + k1.totalBayar());
        System.out.println("Total 2 : " + k2.totalBayar());
        System.out.println("Total 3 : " + k3.totalBayar());
    }
}
