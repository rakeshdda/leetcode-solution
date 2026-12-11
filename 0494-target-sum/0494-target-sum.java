class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;

        int arrSum = 0;
        for (int num : nums) {
            arrSum += num;
        }

        if (arrSum < Math.abs(target)) {
            return 0;
        }

        int total = (target + arrSum);

        if (total % 2 != 0) {
            return 0;
        }

        int S1 = total / 2;

        int[][] t = new int[n + 1][S1 + 1];

        for (int i = 0; i <= n; i++) {
            Arrays.fill(t[i], -1);

        }

        return findCount(nums, S1, n, t);
    }

    public static int findCount(int[] arr, int target, int n, int[][] t) {
        if (n == 0) {
            if (target == 0) {
                return 1;
            }
            return 0;
        }

        if (t[n][target] != -1) {
            return t[n][target];
        }

        if (arr[n - 1] <= target) {
            return t[n][target] = findCount(arr, target - arr[n - 1], n - 1, t) + findCount(arr, target, n - 1, t);
        } else {
            return t[n][target] = findCount(arr, target, n - 1, t);
        }
    }
}