package Generation;

import java.util.Scanner;

public class DSA01020 {
    static String before(String s){
        char[] a = s.toCharArray();
        int i = a.length - 1;
        while (i >= 0 && a[i] == '0'){
            a[i] = '1';
            i--;
        }
        if(i>=0) a[i] = '0';
        return new String(a);
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            String s = sc.next();
            System.out.println(before(s));
        }
    }
}
