package latihan;

class DataNilai {
    int[] nilai;

    public DataNilai(int[] nilai) {
        this.nilai = nilai;
    }

    double rata2() {
        double total = 0;
        for (int n : nilai) total += n;
        return total / nilai.length;
    }
}

public class No6 {

    static DataNilai proses(DataNilai dn) {
        System.out.println("Rata-rata = " + dn.rata2());
        return dn;
    }

    public static void main(String[] args) {
        int[] arr = {80, 90, 75, 85};
        DataNilai dn = new DataNilai(arr);

        proses(dn);
    }
}
