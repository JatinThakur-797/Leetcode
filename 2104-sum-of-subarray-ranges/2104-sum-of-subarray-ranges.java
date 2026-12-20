class Solution {
    public long subArrayRanges(int[] nums) {
        
       return sumSubarrayMax(nums) - sumSubarrayMins(nums);
    }

    public long sumSubarrayMins(int[] arr) {

        int n = arr.length;
        long ans = 0;
        Stack<Integer> s = new Stack<>();

        for (int i = 0; i <= n; i++) {
           
            while (!s.isEmpty() && (i == n || arr[s.peek()] >= arr[i])) {
                int mid = s.pop();
                int left = s.isEmpty() ? -1 : s.peek();
                int right = i;

                long count = (long) (mid - left) * (right - mid);
                ans = (ans + count * arr[mid]);
            }
            s.push(i);
        }
        return ans;
    }

      public long sumSubarrayMax(int[] arr) {

        int n = arr.length;
        long ans = 0;
        Stack<Integer> s = new Stack<>();

        for (int i = 0; i <= n; i++) {
           
            while (!s.isEmpty() && (i == n || arr[s.peek()] <= arr[i])) {
                int mid = s.pop();
                int left = s.isEmpty() ? -1 : s.peek();
                int right = i;

                long count = (long) (mid - left) * (right - mid);
                ans = (ans + count * arr[mid]);
            }
            s.push(i);
        }
        return ans;
    }
}