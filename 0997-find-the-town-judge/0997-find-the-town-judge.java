class Solution {
    public int findJudge(int n, int[][] trust) {

        int[] res = new int[n+1];
        for(int i=0;i<trust.length;i++){
            int a = trust[i][0];
            int b = trust[i][1];

            res[a]=res[a]-1;
            res[b] = res[b]+1;

        }
        for(int j=1;j<=n;j++){
            if(res[j] == n-1){
                return j;
            }
        }
        return -1;
    }
}