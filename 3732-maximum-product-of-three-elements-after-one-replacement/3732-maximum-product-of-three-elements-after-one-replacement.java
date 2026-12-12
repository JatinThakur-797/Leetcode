class Solution {
    public long maxProduct(int[] nums) {
        long first = 0;
        long second = 0;
  
        for(int n : nums){
            n = Math.abs(n);
            if(n > first){ 
                second = first;
                first = n;
            }else if(n > second){
                second = n;
            }
        }
    return first * second * 100_000;
    }
}