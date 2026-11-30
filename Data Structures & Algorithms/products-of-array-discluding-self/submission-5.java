class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] gauche=new int[n];
        int[] droite=new int[n];
        int pg=1;
        int pd=1;
        for(int i=0,j=n-1;i<n && j>=0;i++,j--){
            if(i==0) {gauche[i]=1;}
            else{
                pg*=nums[i-1];
                gauche[i]=pg;
            }
            if(j==n-1) {droite[j]=1;}
            else{
                pd*=nums[j+1];
                droite[j]=pd;
            }
            
        }
        int[] output=new int[n];
        for(int i=0;i<n;i++){
            output[i]=droite[i]*gauche[i];
        }
        return output;


        
    }
}  
