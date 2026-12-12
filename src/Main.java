import java.util.Scanner;
// Hoán vị kế trước
public class Main {
    static void reverse(int[] a, int l, int r){
        while (r > l){
            swap(a, l ,r);
            l++;
            r--;
        }
    }
    static void swap(int[] a, int l, int r){
        int tmp = a[l];
        a[l] = a[r];
        a[r] = tmp;
    }
    static void before(int[] a){
        int i = a.length - 2;
        while (i >= 0 && a[i] < a[i + 1]){
            i--;
        }
        if(i < 0){
            reverse(a, 0, a.length - 1);
        }else {
            int j = a.length - 1;
            while (a[j] > a[i]){
                j--;
            }
            swap(a, i, j);
            reverse(a, i + 1, a.length - 1);
        }
        for(int x : a){
            System.out.print(x + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            int N = sc.nextInt();
            int[] arr = new int[N];
            for(int i = 0; i < N; i++){
                arr[i] = sc.nextInt();
            }
            before(arr);
        }
    }
}


// INPUT                                         OUTPUT
//3
//3
//1 3 2                                          1 2 3
//3
//1 2 3                                          3 2 1
//4
//2 3 1 4                                        2 1 4 3