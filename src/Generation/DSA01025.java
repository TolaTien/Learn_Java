package Generation;

import java.util.Scanner;

public class DSA01025 {
    static boolean next(int[] a, int n, int k){
        int i = a.length - 1;
        while (i >= 0 && a[i] == n - k + i + 1){
            i--;
        }
        if(i < 0) return false;
        a[i]++;
        for(int j = i + 1; j< k; j++){
            a[j] = a[j - 1] + 1;
        }
        return true;
    }
    static String toname(int[] a){
        String s = "";
        for(int x : a) {
            s += (char) (x);
        }
        return s;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] arr = new int[k];
            for(int i = 0; i < k; i++){
                arr[i] = 65 +i;
            }
            while (true){
                System.out.println(toname(arr));
                if(!next(arr, n + 64, k)) break;
            }
        }
    }
}
