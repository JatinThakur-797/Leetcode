class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int  m = matrix.length;
        int n = matrix[0].length;
        int sRow = 0, sCol = 0;
        int eRow = m-1, eCol = n-1;
        List<Integer> list = new ArrayList<>();
        while(sRow <= eRow && sCol <= eCol){

           for (int col = sCol; col <= eCol; col++) {
                list.add(matrix[sRow][col]);
            }
            sRow++;

           for (int row = sRow; row <= eRow; row++) {
                list.add(matrix[row][eCol]);
            }
            eCol--;

           if (sRow <= eRow) {
                for (int col = eCol; col >= sCol; col--) {
                    list.add(matrix[eRow][col]);
                }
                eRow--;
            }

           if (sCol <= eCol) {
                for (int row = eRow; row >= sRow; row--) {
                    list.add(matrix[row][sCol]);
                }
                sCol++;
            }

        }
        return list;

        
    }
}