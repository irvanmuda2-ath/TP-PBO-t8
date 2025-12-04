package latihan;

import java.util.Scanner;

public class No3 {

    int angka;

    public No3(int angka) {
        this.angka = angka;
    }

    String toBiner() {
        return Integer.toBinaryString(angka);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan bilangan : ");
        int x = sc.nextInt();

        No3 bn = new No3(x);
        System.out.println("Biner : " + bn.toBiner());
    }
}
