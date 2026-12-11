package Generation;

import java.util.Scanner;

public class DSA01010 {
    static boolean next(int[] a, int n, int k){
        int i = a.length - 1;
        while (i >=0 && a[i] == n - k + i + 1){
            i--;
        }
        if(i < 0) return false;
        a[i]++;
        for(int j = i + 1; j < k; j++){
            a[j] = a[j - 1] + 1;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-->0){
            int N = sc.nextInt();
            int K = sc.nextInt();
            int[] arr = new int[K];
            int[] brr = new int[K];
            int cnt = K;
            for(int i = 0; i < K; i++){
                arr[i] = sc.nextInt();
                brr[i] = arr[i];
            }
            if(next(arr, N, K)) {
                for (int x : arr) {
                    for (int t : brr) {
                        if (x == t) cnt--;
                    }
                }
                System.out.println(cnt);
            }else {
                System.out.println(K);
            }
        }
    }
}
// 1 3 5
// 1 4 5