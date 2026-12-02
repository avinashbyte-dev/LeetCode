class Solution {
    public int lengthOfLongestSubstring(String s){
        HashSet<Character> map = new HashSet<>();
        int l = 0;
        int max = 0;
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);

            while(map.contains(ch)){
                map.remove(s.charAt(l));
                l = l+1;
            }
            map.add(ch);
            max = Math.max(max,i-l+1);

        }
        return max;
    }
}