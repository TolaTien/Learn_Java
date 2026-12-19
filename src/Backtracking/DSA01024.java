package Backtracking;

import java.util.*;

public class DSA01024 {
    static int n, k;
    static String[] arr;
    static List<String> names =  new ArrayList<>();
    static void backtrack(int i, int j){
        if(i == k){
            for(String x : arr){
                System.out.print(x + " ");
            }
            System.out.println();
            return;
        }
        for(int t = j; t < names.size(); t++){
            arr[i] = names.get(t);
            backtrack(i + 1, t+ 1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        Set<String> set = new TreeSet<>();
        for(int i = 0; i < n; i++){
            set.add(sc.next());
        }
        names.addAll(set);
        arr = new String[k];
        backtrack(0,0);
    }
}
/*
import java.util.*;

public class Main {
    static int K;
    static List<String> names = new ArrayList<>();
    static List<String> current = new ArrayList<>();
    static StringBuilder sb = new StringBuilder();

    public static void backtrack(int start) {
        if (current.size() == K) {
            for (int i = 0; i < K; i++) {
                sb.append(current.get(i));
                if (i < K - 1) sb.append(" ");
            }
            sb.append("\n");
            return;
        }

        // Duyệt từ start đến hết danh sách (có cắt nhánh để đảm bảo còn đủ phần tử)
        for (int i = start; i <= names.size() - (K - current.size()); i++) {
            current.add(names.get(i));
            backtrack(i + 1);
            current.remove(current.size() - 1); // Quay lui (backtrack)
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int N = sc.nextInt();
        K = sc.nextInt();

        Set<String> uniqueNames = new TreeSet<>();
        for (int i = 0; i < N; i++) {
            uniqueNames.add(sc.next());
        }

        names.addAll(uniqueNames);

        if (K <= names.size()) {
            backtrack(0);
            System.out.print(sb.toString());
        }
        sc.close();
    }
}
*/