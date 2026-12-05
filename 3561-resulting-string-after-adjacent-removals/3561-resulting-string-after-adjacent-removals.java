class Solution {
    public String resultingString(String s) {
        char ch[]=s.toCharArray();
        int n=ch.length;
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            int len=sb.length();
            if(len>0 &&(Math.abs(ch[i]-sb.charAt(len-1)) ==1 || Math.abs(ch[i]-sb.charAt(len-1)) ==25)) {
                sb.deleteCharAt(len-1);
            }else{
                sb.append(ch[i]);
            }   
        }
        return new String(sb);
    }
}