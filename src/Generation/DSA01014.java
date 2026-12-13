package Generation;

import java.util.Scanner;

public class DSA01014 {
    static boolean next(int[] a, int n, int k){
        int i = a.length - 1;
        while (i >= 0 && a[i] == n - k + i + 1){
            i--;
        }
        if(i  < 0 ) return false;
        a[i]++;
        for(int j = i + 1; j < k; j++){
            a[j] = a[j - 1] + 1;
        }
        return true;
    }
    static boolean check(int[] a, int s){
        for(int x : a){
            s -= x;
        }
        return s == 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true){
            int n = sc.nextInt();
            int k = sc.nextInt();
            int s = sc.nextInt();
            int cnt = 0;
            if(n == 0 && k == 0 && s == 0) break;
            int[] arr = new int[k];
            for(int i = 0; i < k; i++){
                arr[i] = i +1;
            }
            if(k > n) {
                System.out.println(0);
                continue;
            }
            while (true){
                if(check(arr, s)) cnt++;
                if(!next(arr, n, k)) break;
            }
            System.out.println(cnt);
        }
    }
}
