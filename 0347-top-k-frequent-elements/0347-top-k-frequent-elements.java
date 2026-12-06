class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        int[] res = new int[k];

       

        int idx = 0;
        while(idx < k){
            int max_freq = 0;
            int max_ele = 0;
            for(int key : map.keySet()){
                if(map.get(key) > max_freq){
                    max_freq = map.get(key);
                    max_ele = key;
                }
            }

            res[idx] = max_ele;
            idx++;

            map.remove(max_ele);
        }

        return res;
    }
}