class Solution {
    public int secondHighest(String s) {
        int first = -1;
        int second = -1;

        for(char c : s.toCharArray()){
            if(c >= '0' && c <= '9'){
                int ch = c - '0';
                if(ch > first){
                    second = first;
                    first = ch;
                }else if(ch > second && ch != first){
                    second = ch;
                }
            }
        }
    return second;
    }
}