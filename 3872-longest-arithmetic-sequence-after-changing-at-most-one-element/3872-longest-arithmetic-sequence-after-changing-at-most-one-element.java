class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 2);
        Arrays.fill(right, 2);
        left[0] = 1;
        right[n - 1] = 1;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = Math.max(right[1] + 1, left[n - 2] + 1);

        for (int i = 1; i < n - 1; i++) {
            int l = i - 1;
            int r = i + 1;

            ans = Math.max(ans, Math.max(left[l] + 1, right[r] + 1));

            long gap = (long) nums[r] - nums[l];
            if (gap % 2 == 0) {
                long diff = gap / 2;
                int currLen = 3;

                if (l > 0 && (long) nums[l] - nums[l - 1] == diff) {
                    currLen += left[l] - 1;
                }
                if (r < n - 1 && (long) nums[r + 1] - nums[r] == diff) {
                    currLen += right[r] - 1;
                }

                ans = Math.max(ans, currLen);
            }
        }

        return ans;
    }
}