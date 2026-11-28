class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> set=new HashSet<>();
        for(int e:nums){
            boolean b=set.add(e);
            if(!b) return true;
        }
        return false;
        
    }
}