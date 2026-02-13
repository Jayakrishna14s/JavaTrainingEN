import java.util.*;
import java.io.*;

class Main {
    public static void printCommonElements(int[] arr1, int n1, int[] arr2, int n2) {
        HashSet<Integer> firstArr = new HashSet<>();
        for(int el: arr1) firstArr.add(el);

        HashSet<Integer> result = new HashSet<>();
        for(int el: arr2) {
            if(firstArr.contains(el)) {
                result.add(el);
            }
        }


        for(int el: result) System.out.print(el + " ");
        System.out.println();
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

        printCommonElements(arr1, n1, arr2, n2);
        sc.close();
        return;
    }
}