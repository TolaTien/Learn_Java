package Generation;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DSA01015 {
    static boolean next(int[] a){
        int i = a.length - 1;
        while (i >= 0 && a[i] == 9){
            a[i] = 0;
            i--;
        }
        if(i < 0) return false;
        a[i] = 9;
        return true;
    }
    static long tolong(int[] a){
        long res = 0;
        for(int x : a){
            res = res * 10 +x;
        }
        return res;
    }
    public static void main(String[] args) {
        List<Long> list = new ArrayList<>();
        int[] arr = new int[18];
        while (next(arr)){
            list.add(tolong(arr));
        }
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            int n = sc.nextInt();
            for(long x : list){
                if( x % n == 0 && x != 0){
                    System.out.println(x);
                    break;
                }
            }
        }
    }
}
