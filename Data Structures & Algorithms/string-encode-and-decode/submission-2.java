class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb=new StringBuilder();
        for(String s: strs){
            sb.append(s.length()).append("#").append(s);
        }
        return sb.toString();

    }

    public List<String> decode(String str) {
        char[] arr=str.toCharArray();
        List<String> list=new ArrayList<>();
        int i=0;
        while(i<str.length()){
            int j=str.indexOf('#',i);
            int n=Integer.parseInt(str.substring(i,j));
            String s=str.substring(j+1,n+j+1);
            list.add(s);
            i=n+j+1;
        }
        return list;   
    }
}
