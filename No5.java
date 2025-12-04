package latihan;

class PersegiPanjang {
    int panjang, lebar;

    public PersegiPanjang(int p, int l) {
        this.panjang = p;
        this.lebar = l;
    }

    int luas() {
        return panjang * lebar;
    }
}

public class No5 {

    static int luasHitam(PersegiPanjang luar, PersegiPanjang dalam) {
        return luar.luas() - dalam.luas();
    }

    public static void main(String[] args) {
        PersegiPanjang luar = new PersegiPanjang(10, 6);
        PersegiPanjang dalam = new PersegiPanjang(8, 4);

        System.out.println("Luas bidang hitam = " + luasHitam(luar, dalam));
    }
}
