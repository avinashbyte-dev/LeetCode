class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int l = 0;
        HashMap<Character,Integer> map1 = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();

        int k = p.length();
        for(int r=0;r<p.length();r++){
            map1.put(p.charAt(r),map1.getOrDefault(p.charAt(r),0)+1);


        }
        // a:1 ,b:1,c:1
        ArrayList<Integer> li = new ArrayList<>();
        for(int r=0;r<s.length();r++){
            map2.put(s.charAt(r),map2.getOrDefault(s.charAt(r),0)+1);

            if(r-l+1 == k){
                if(map1.equals(map2)){
                    li.add(l);
                }
                map2.put(s.charAt(l),map2.get(s.charAt(l)) - 1);
                if(map2.get(s.charAt(l)) == 0){
                    map2.remove(s.charAt(l));
                }
                l++;

            }


        }

        return li;

    }
}