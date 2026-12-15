class Solution {
    public int totalFruit(int[] fruits) {
       HashMap<Integer,Integer> countMap = new HashMap<>();
       int maxFruits = 0;
       int n = fruits.length , left = 0;
       for(int i = 0 ; i < n ;i++){
         countMap.merge(fruits[i], 1, Integer::sum);


        while(countMap.size() > 2){
            int leftFruit = fruits[left];
           countMap.merge(leftFruit, -1, Integer::sum);
           if (countMap.get(leftFruit) == 0) {
                countMap.remove(leftFruit);
            }
            left++;
        }

        maxFruits = Math.max(maxFruits, i - left + 1);
        }
       return maxFruits;
    }
}