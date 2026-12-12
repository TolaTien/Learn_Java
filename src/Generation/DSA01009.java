package Generation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class DSA01009 {
    static boolean next(char[] a){
        int i = a.length - 1;
        while (i >=0 && a[i] == 'B'){
            a[i] ='A';
            i--;
        }
        if(i < 0) return false;
        a[i] = 'B';
        return true;
    }
    static boolean check(char[] a, int k){
        int cnt = 0;
        int len = 0;
        for(char x : a){
            if(x == 'A'){
                len++;
                if(len > k) return false;
            }else {
                if(len ==k) cnt++;
                len = 0;
            }
        }
        if(len == k) cnt++;
        return cnt == 1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        char[] arr = new char[N];
        Arrays.fill(arr, 'A');
        List<String> st = new ArrayList<>();
        int cnt = 0;
        while (true){
            if(check(arr, K)){
                st.add(new String(arr));
                cnt++;
            }
            if(!next(arr)) break;
        }
        System.out.println(cnt);
        for(String x : st){
            System.out.println(x);
        }
    }
}
