class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] res = new int[rows*cols];
        int index=0;

        for(int i =0;i<rows;i++){
            for(int j =0;j<cols;j++){
                res[index++]=matrix[i][j];
            }
        }
        Arrays.sort(res);
        return res[k-1];
    }
}