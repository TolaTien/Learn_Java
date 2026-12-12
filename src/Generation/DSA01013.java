package Generation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class DSA01013 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            String s = sc.next();
            List<String> gray = new ArrayList<>();
            gray.add("0");
            gray.add("1");
            int n = s.length();
            for(int i = 2; i <= n; i++){
                int size = gray.size();
                for(int j = size - 1; j >= 0; j--){
                    gray.add("1" + gray.get(j));
                }
                for(int j = 0; j < size; j++){
                    gray.set(j, "0" + gray.get(j));
                }
            }
            int idx = gray.indexOf(s);
            StringBuilder binary = new StringBuilder(Integer.toBinaryString(idx));
            while (binary.length() < n){
                binary.insert(0, "0");
            }
            System.out.println(binary);
        }
    }
}
