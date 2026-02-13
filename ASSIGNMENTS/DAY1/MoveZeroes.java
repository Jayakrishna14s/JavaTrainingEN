import java.util.*;
import java.io.*;

class Main {
    public static void moveZeroes(int[] arr, int n) {
        int p = 0;
        for(int i = 0; i < n; i++) {
            if(arr[i] != 0) {
                arr[p++] = arr[i];
            }
        }
        
        for(int i = p; i < n; i++) {
            arr[i] = 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        moveZeroes(arr, n);
        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        sc.close();
        return;
    }
}