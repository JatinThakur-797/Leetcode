class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;
        for(String w : words){
            if(idx >= s.length()) break;
            for(int i = 0 ; i<w.length() ; i++){
                if(idx >= s.length() || w.charAt(i) != s.charAt(idx)) return false;
                idx++;
            }
        }
        return idx == s.length();

    }
}