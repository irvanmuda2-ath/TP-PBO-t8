package latihan;

public class No7 {

    static void tampilkan(int[] data) {
        for (int x : data) {
            System.out.print(x + " ");
        }
    }

    public static void main(String[] args) {
        int[] deret = {6, 12, 24, 48, 96};

        tampilkan(deret); // pass by reference
    }
}
