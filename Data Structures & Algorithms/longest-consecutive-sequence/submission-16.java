class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set=new HashSet<>();
        for(int i:nums){
            set.add(i);
        }
        
        List<Integer> starts=new ArrayList<>();
        int max=0 ;
        for(int i=0;i<nums.length;i++){
           
            int start=nums[i];
            if(!set.contains(start-1)){
                int cpt=1;
                while(set.contains(start+1)){
                    cpt++;
                    start++;
                }
                max=Math.max(max,cpt);
            }
            
        }
        
        return max;

        
        
    }
}
