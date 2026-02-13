// check if two arrays have same elements in any order

import java.util.*;
import java.io.*;

class Main {
    public static boolean areArraysEqual(int[] arr1, int n1, int[] arr2, int n2) {
        if(n1 != n2) return false;

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < n1; i++) {
            map.put(arr1[i], map.getOrDefault(arr1[i], 0) + 1);
            map.put(arr2[i], map.getOrDefault(arr2[i], 0) - 1);
        }

        int z = 0;
        for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
            z += entry.getValue() == 0 ? 1 : 0;
        }

        return z == map.size();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];
        for(int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];
        for(int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }

        System.out.println(areArraysEqual(arr1, n1, arr2, n2) ? "Arrays are equal" : "Arrays are not equal");
        sc.close();
        return;
    }
}