class Solution {
    public int sumSubarrayMins(int[] arr) {
      int MOD = 1_000_000_007;
        int n = arr.length;
        long ans = 0;
        Stack<Integer> s = new Stack<>();

        for (int i = 0; i <= n; i++) {
            // Pop while current element is smaller than or equal to stack top
            while (!s.isEmpty() && (i == n || arr[s.peek()] >= arr[i])) {
                int mid = s.pop();
                int left = s.isEmpty() ? -1 : s.peek();
                int right = i;

                long count = (long) (mid - left) * (right - mid);
                ans = (ans + count * arr[mid]) % MOD;
            }
            s.push(i);
        }
        return (int) ans;
    }
}