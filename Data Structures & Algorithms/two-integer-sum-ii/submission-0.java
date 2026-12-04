class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i=0,j=numbers.length-1,e;

        while(i<j){
            e=target-numbers[i];
            while(numbers[j]>e ) j--;
            if(numbers[j]==e){return new int[]{i+1,j+1};}
            else i++;
        }
        return new int[]{0,0};
        
    }
}
