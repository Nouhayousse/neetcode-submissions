class Solution {
    public boolean isPalindrome(String s) {
        // trim 
        // get rid of non Alphanumerical chars!
        // get rid of spaces !
        // reverse the string & compare to the other one !
        // return if equals or naah 

        s=s.replaceAll("[^a-zA-Z0-9]","");
        StringBuilder sb=new StringBuilder(s);
        sb.reverse();
        if(sb.toString().equalsIgnoreCase(s)) return true;
        return false;

        
    }
}
