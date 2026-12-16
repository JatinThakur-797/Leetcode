class Solution {
    public String frequencySort(String s) {
      Map<Character, Integer> map = new HashMap<>();
        Character[] ch = new Character[s.length()];
        int i = 0;
        for (char c : s.toCharArray()) {
            ch[i] = c;
            i++;
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        Arrays.sort(ch, (a, b) -> {
            int freqCompare = map.get(b).compareTo(map.get(a));
            return freqCompare != 0 ? freqCompare : Character.compare(a, b); 
        });

        StringBuilder ans = new StringBuilder();
        for (i = 0; i < ch.length; i++) {
            ans.append(ch[i]);
        }
        return ans.toString();
    }
}