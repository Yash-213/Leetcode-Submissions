class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalSum = 0;
        for (int num : nums)
            totalSum += num;
        
        long min = Long.MAX_VALUE;
        long leftSum = 0;
        int idx = 0;
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long leftAvg = leftSum / (i + 1);

            long rightSum = totalSum - leftSum;
            long rightAvg = n - i - 1 != 0 ? 
                rightSum / (n - i - 1) : 
                0;
                
            long diff = Math.abs(rightAvg - leftAvg);
            if (min > diff) {
                min = diff;
                idx = i;
            }
        }
        return idx;
    }
}