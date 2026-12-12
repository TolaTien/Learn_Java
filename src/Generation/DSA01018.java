package Generation;

import java.util.Scanner;

public class DSA01018 {
    static void before(int[] a, int n, int k){
        int i = k;
        while (i > 0 && a[i] - a[i - 1] == 1){
            i--;
        }
        if(i == 0){
            for(int j = 1; j <= k; j++){
                a[j] = n - k + j;
            }
        }else {
            a[i]--;
            for(int j = i + 1; j <= k; j++){
                a[j] = n - k + j;
            }
        }
        for(int x = 1; x <= k; x++){
            System.out.print(a[x] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            int N  = sc.nextInt();
            int K = sc.nextInt();
            int[] arr = new int[K + 1];
            arr[0] = 0;
            for(int i = 1; i <= K; i++){
                arr[i] = sc.nextInt();
            }
            before(arr, N, K);
        }
    }
}
