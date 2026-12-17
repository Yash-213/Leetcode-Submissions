class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 1; i < n; i++) {
            left[i] = 2;

            if (i >= 2 &&
                (long) nums[i] - nums[i - 1] ==
                (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;

            if (i + 2 < n &&
                (long) nums[i + 1] - nums[i] ==
                (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 1;

        for (int i = 1; i < n; i++) {
            ans = Math.max(ans, left[i]);
        }

        for (int i = 0; i < n; i++) {
            if (i >= 2) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            if (i + 2 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            if (i > 0 && i + 1 < n) {
                long diff = (long) nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {
                    long d = diff / 2;

                    int l = 1;
                    int r = 1;

                    if (i >= 2 &&
                        (long) nums[i - 1] - nums[i - 2] == d) {
                        l = left[i - 1];
                    }

                    if (i + 2 < n &&
                        (long) nums[i + 2] - nums[i + 1] == d) {
                        r = right[i + 1];
                    }

                    ans = Math.max(ans, l + 1 + r);
                }
            }
        }

        return Math.min(ans, n);
    }
}
