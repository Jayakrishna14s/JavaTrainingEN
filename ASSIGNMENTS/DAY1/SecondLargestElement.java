import java.util.*;
import java.io.*;


class Main {
    public static int SecondMax(int[] arr, int n) {
        int first = arr[0], second = Integer.MIN_VALUE;

        for(int i = 1; i < n; i++) {
            if(arr[i] > first) {
                second = first;
                first = arr[i];
            } else if(arr[i] > second) {
                second = arr[i];
            }
        }

        return second;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(SecondMax(arr, n));
        sc.close();
        return;
    }
}