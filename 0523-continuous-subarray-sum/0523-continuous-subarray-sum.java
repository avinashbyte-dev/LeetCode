class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        int sum = 0;
        for(int p=0;p<nums.length;p++){
            sum = sum + nums[p];
            int rem = sum%k;
            if(map.containsKey(rem)){
                if(p-map.get(rem)>=2){
                    return true;
                }
            }
            else{
                map.put(rem,p);
            }
        }  
    return false;
    }
}