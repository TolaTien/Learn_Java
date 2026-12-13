package Generation;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DSA01017 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            String s = sc.next();
            int n = s.length();
            List<String> list = new ArrayList<>();
            list.add("0");
            list.add("1");
            for(int i = 2; i <= n; i++){
                int size = list.size();
                for(int j = size - 1; j >= 0; j--){
                    list.add("1" + list.get(j));
                }
                for(int j = 0; j < size; j++){
                    list.set(j, "0" + list.get(j));
                }
            }
            int idx = Integer.parseInt(s, 2);
            System.out.println(list.get(idx));
        }
    }
}
