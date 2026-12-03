// # Maximum Total Earnings with Trigger Doubling

// ## Problem Statement

// You are given an array `a` of `N` integers. You must select a **subsequence** (maintaining order). Items are collected in order. The **K-th, 2K-th, 3K-th, ...** collected item is a **"trigger"**. The **next item collected after a trigger** earns **double its value**.

// Find the **maximum total earnings**.

// ## Input Format

// 1. The first line contains an integer `N`, denoting the number of items.
// 2. The second line contains an integer `K`, denoting the trigger period (every K-th collection triggers a double).
// 3. The next line contains `N` space-separated integers representing the array `a`.

// ## Constraints

// - `1 <= N <= 10^4`
// - `1 <= K <= N`
// - `1 <= a[i] <= 10^2`

// ## Sample Test Case

// ### Input
// ```text
// 3
// 1
// 10 20 30
  
import java.util.*;

public class MaximumEarning {

    public static long solve(int index, int rem, int isDoubled,
                             int N, int K, int[] arr, Long[][][] memo) {
        if (index == N) return 0;

        if (memo[index][rem][isDoubled] != null) {
            return memo[index][rem][isDoubled];
        }

        long skip = solve(index + 1, rem, isDoubled, N, K, arr, memo);

        long currentVal = arr[index];
        if (isDoubled == 1) {
            currentVal *= 2;
        }

        int nextRem = (rem + 1) % K;
        int nextDoubled = (nextRem == 0) ? 1 : 0;

        long take = currentVal + solve(index + 1, nextRem, nextDoubled, N, K, arr, memo);

        memo[index][rem][isDoubled] = Math.max(skip, take);
        return memo[index][rem][isDoubled];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int K = sc.nextInt();

        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        Long[][][] memo = new Long[N + 1][K + 1][2];

        long result = solve(0, 0, 0, N, K, arr, memo);

        System.out.println(result);
        sc.close();
    }
}
