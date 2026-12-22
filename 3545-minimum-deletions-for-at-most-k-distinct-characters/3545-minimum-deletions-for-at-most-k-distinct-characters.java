class Solution {
    public int minDeletion(String s, int k) {
       Map<Character, Integer> map = new HashMap<>();
       for(char c : s.toCharArray()){
        map.put(c, map.getOrDefault(c, 0) + 1);
       }

       if(map.size() == k) return 0;
    List<Integer> arr = new ArrayList<>(map.values());

    Collections.sort(arr);
   
  int ans = 0;
        int toDelete = arr.size() - k;
        for (int i = 0; i < toDelete; i++) {
            ans += arr.get(i);
        }
return ans;
    }
}