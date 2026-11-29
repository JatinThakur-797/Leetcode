class Solution {
    int[][] dp;
    public int helper(int prev , int i , int[] nums){
        if(i >= nums.length)return 0;
        if(dp[i][prev + 1] != -1) return dp[i][prev + 1];
        int curr = nums[i];
        int skip = helper(prev, i+1 , nums);
        int take = 0;

        if(prev == -1 || nums[i] > nums[prev]){
            take = 1+ helper(i, i+1, nums);
        }

        return dp[i][prev + 1] = Math.max(take, skip);
        
    }
    public int lengthOfLIS(int[] nums) {
        if(nums.length == 1) return 1;
        int ans = 0;
        
        int n = nums.length;
        dp = new int[n][n+1];

        for(int[] d : dp){
            Arrays.fill(d, -1);
        }
       
        return helper(-1, 0, nums);
    }
}