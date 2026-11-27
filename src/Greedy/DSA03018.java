package Greedy;

import java.util.Scanner;
//SỐ MAY MẮN
public class DSA03018 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            int n = sc.nextInt();
            int cnt4 = -1;
            int cnt7 = -1;

            for(int i = n/7; i >= 0; i--){
                int x = n - 7 * i;
                if(x % 4 == 0){
                    cnt7 = i;
                    cnt4 = x / 4;
                    break;
                }
            }
            if(cnt4 != -1){
                for (int i = 0; i < cnt4; i++){
                    System.out.print(4);
                }
                for (int j = 0; j < cnt7; j++){
                    System.out.print(7);
                }
                System.out.println();
            }else System.out.println(-1);
        }
    }
}
