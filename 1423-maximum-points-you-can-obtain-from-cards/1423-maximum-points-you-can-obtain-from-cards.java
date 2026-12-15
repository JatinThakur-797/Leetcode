class Solution {
    public int maxScore(int[] nums, int k) {
        // 
        int n = nums.length;
      int max = Math.max(nums[0] , nums[n-1]);
      if(k == 1) return max;
        int[] pre = new int[n];
        pre[0] = nums[0];
        for(int i = 1 ; i<n ; i++){
            pre[i] = pre[i-1] + nums[i];
        }
        
        if(k == n) return pre[n-1];

        int left = 0;
        int right = n-k-1;
        int un = Integer.MAX_VALUE;
        while(right < n){
            int sum = pre[right] - (left > 0 ? pre[left-1] : 0);
            un = Math.min(sum, un);
            left++; right++;
        }

        return pre[n-1] - un;

    }
}