class Solution {
    public int[] findDegrees(int[][] matrix) {
        int[] res = new int[matrix[0].length];
        int idx = 0;
        for(int i=0;i<matrix.length;i++){
            int c =0;
            for(int j=0;j<matrix.length;j++){
                if(matrix[i][j] == 1){
                    c++;
                }
            }
        res[idx] = c;
        idx++;
        }
        return res;
    }
}