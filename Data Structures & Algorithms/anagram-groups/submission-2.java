class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();
        
        for(int i=0;i<strs.length;i++){
           String s=strs[i];
           char[] cs=s.toCharArray();
           Arrays.sort(cs);
           s=new String(cs);
            if(map.containsKey(s))
                map.get(s).add(strs[i]);
            else{
                List<String> grp=new ArrayList<>();
                grp.add(strs[i]);
                map.put(s,grp) ;   
            }    
        }
        
        return new ArrayList<>(map.values());
    }
}
