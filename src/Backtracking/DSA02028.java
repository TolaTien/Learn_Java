package Backtracking;

import java.util.Scanner;

public class DSA02028 {
    static int n, k, target, ans = 0;
    static int[] arr;

    // idx: chỉ số phần tử đang xét
    // currentSum: tổng của nhóm hiện tại
    // count: số nhóm đã chốt
    static void Try(int idx, int currentSum, int count) {
        if (idx == n) {
            if (count == k) {
                ans++;
            }
            return;
        }

        // Cộng phần tử arr[idx] vào nhóm hiện tại
        int newSum = currentSum + arr[idx];

        // Lựa chọn 1: Nếu tổng vừa đủ target thì thử chốt nhóm tại đây
        if (newSum == target && count < k) {
            Try(idx + 1, 0, count + 1);
        }

        // Lựa chọn 2: Không chốt nhóm, tiếp tục cộng phần tử sau vào nhóm này
        // (Chỉ hợp lệ nếu chưa phải là phần tử cuối cùng của mảng)
        if (idx < n - 1) {
            Try(idx + 1, newSum, count);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        arr = new int[n];
        int totalSum = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            totalSum += arr[i];
        }

        if (totalSum % k != 0) {
            System.out.println(0);
            return;
        }

        target = totalSum / k;
        Try(0, 0, 0);
        System.out.println(ans);
    }
}