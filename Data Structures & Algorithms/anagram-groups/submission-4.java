class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();
        
        for(int i=0;i<strs.length;i++){
           char[] cs=strs[i].toCharArray();
           Arrays.sort(cs);
           String s=new String(cs);
            map.putIfAbsent(s,new ArrayList<>());
            map.get(s).add(strs[i]);
            
        // map.put(str,new ArrayList<>(Arrays.asList(strs[i])));   
               
        }
        
        return new ArrayList<>(map.values());
    }
}
