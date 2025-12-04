package latihan;

import java.util.Scanner;

public class No1 {

    int angka;

    public No1(int angka) {
        this.angka = angka;
    }

    int hitungFaktorial() {
        int hasil = 1;
        for (int i = 1; i <= angka; i++) {
            hasil *= i;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan angka : ");
        int x = sc.nextInt();

        No1 f = new No1(x);
        System.out.println("Faktorial = " + f.hitungFaktorial());
    }
}
