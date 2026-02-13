import java.util.*;
import java.io.*;

class Main {
    public static int MaxElement(int[] arr, int n) {
        int res = arr[0];
        for(int i = 1; i < n; i++) {
            res = Math.max(res, arr[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(MaxElement(arr, n));
        sc.close();
        return;
    }
}