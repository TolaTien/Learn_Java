import java.util.Scanner;

public class Main{
    static boolean next(int[] a, int n, int k){
        int i = a.length - 1;
        while (i >=  0 && a[i] == n - k + i + 1){
            i--;
        }
        if(i< 0) return false;
        a[i]++;
        for(int j = i + 1; j < k; j++){
            a[j] = a[j - 1] + 1;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[k];
        for(int i = 1; i <= k; i++) {
            arr[i - 1] = i;
        }
        while (true){
            for (int x : arr) {
                System.out.print(x + " ");
            }
            System.out.println();
            if(!next(arr, n, k)) break;
        }
    }
}
