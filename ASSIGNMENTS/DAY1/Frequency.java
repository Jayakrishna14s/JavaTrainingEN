import java.util.*;
import java.io.*;

class Main {
    public static void printFrequencies(int[] arr, int n) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
            int k = entry.getKey(), v = entry.getValue();
            System.out.println(k + " ---> " + v);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        printFrequencies(arr, n);
        sc.close();
        return;
    }
}