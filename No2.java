package latihan;

import java.util.Scanner;

public class No2 {
    int bil, pangkat;

    public No2(int bil, int pangkat) {
        this.bil = bil;
        this.pangkat = pangkat;
    }

    int hitungPangkat() {
        int hasil = 1;
        for (int i = 0; i < pangkat; i++) {
            hasil *= bil;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Bilangan   : ");
        int b = sc.nextInt();
        System.out.print("Pangkat    : ");
        int p = sc.nextInt();

        No2 pk = new No2(b, p);
        System.out.println("Hasil = " + pk.hitungPangkat());
    }
}
