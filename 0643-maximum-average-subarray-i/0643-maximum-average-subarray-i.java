class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        int sum = 0;
        int res[] = new int[nums.length - k + 1];
        int l = 0;
        for(int r = 0;r<nums.length;r++){
            sum += nums[r];
            if(r-l+1 == k){
                res[l] = sum;
                sum = sum - nums[l];
                l = l+1;
            }
        }
        int max = res[0];
        for(int i=1;i<res.length;i++){
            max = Math.max(max,res[i]);
        }

        double avg = (double)max/k;

        return avg;
    }
}