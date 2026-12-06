class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> map1 = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();

        for(int i=0;i<t.length();i++){
            map1.put(t.charAt(i),map1.getOrDefault(t.charAt(i),0)+1);
        }

        int req = map1.size();
        int form = 0;
        int min = Integer.MAX_VALUE;
        int st = 0;
        int l=0;

        for(int r=0;r<s.length();r++){
            char ch = s.charAt(r);
            map2.put(ch,map2.getOrDefault(ch,0)+1);
            if(map1.containsKey(ch) && map1.get(ch).equals(map2.get(ch))){
                form = form+1;
            }

            while(form == req){
                if(r-l+1 < min){
                    min = Math.min(min,r-l+1);
                    st = l;
                }
                
                char rc = s.charAt(l);
                map2.put(rc,map2.get(rc)-1);
                if(map1.containsKey(rc) && map1.get(rc) > map2.get(rc)){
                    form = form -1;
                }

                l = l+1;
                
            }
        }

        if(min == Integer.MAX_VALUE){
            return "";
        }

        return s.substring(st,st+min);

    }
}