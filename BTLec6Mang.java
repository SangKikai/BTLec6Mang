package Lec6Array;

import java.util.Scanner;

public class BTLec6Mang {

    public static void nhapMang(int[] a, Scanner sc) {
        for (int i = 0; i < a.length; i++) {
            System.out.print("a[" + i + "] = ");
            a[i] = sc.nextInt();
        }
    }

    public static void inMang(int[] a) {
        System.out.print("Mang vua nhap: ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static void inDaoNguoc(int[] a) {
        System.out.print("Mang dao nguoc: ");
        for (int i = a.length - 1; i >= 0; i--) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static void inSoChan(int[] a) {
        System.out.print("Cac so chan: ");
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                System.out.print(a[i] + " ");
            }
        }
        System.out.println();
    }

    public static int tongChiaHet3va5(int[] a) {
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 3 == 0 && a[i] % 5 == 0) {
                sum += a[i];
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so phan tu: ");
        int n = sc.nextInt();
        int[] a = new int[n];

        nhapMang(a, sc);
        inMang(a);
        inDaoNguoc(a);
        inSoChan(a);
        System.out.println("Tong cac so chia het cho 3 va 5: " + tongChiaHet3va5(a));
    }
}