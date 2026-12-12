package Generation;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
// Toán tử ">>": 2^k * (a * 2^k) <=> a >> k
// Toán tử "<<": 2^k * (a / 2^k) <=> a << k
public class DSA01012{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            int n = sc.nextInt();
            List<String> list = new ArrayList<>();
            list.add("0");
            list.add("1");
            for(int i = 2; i <= n; i++){
                int size = list.size();
                for(int j = size - 1; j >=0; j--){
                    list.add("1" + list.get(j));
                }
                for(int j = 0; j < size; j++){
                    list.set(j, "0" + list.get(j));
                }
            }
            for(String x : list){
                System.out.print(x + " ");
            }
            System.out.println();

        }
    }
}