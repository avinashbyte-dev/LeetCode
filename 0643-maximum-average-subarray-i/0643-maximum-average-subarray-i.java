class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int max = Integer.MIN_VALUE;
        int l = 0;
        int sum = 0;
        for(int r=0;r<nums.length;r++){
            sum = sum + nums[r];
            if(r-l+1 == k){
                max = Math.max(max,sum);
                sum = sum - nums[l];
                l = l+1;
            }
        }
        double avg = (double)max/k;

        return avg;
    }
}