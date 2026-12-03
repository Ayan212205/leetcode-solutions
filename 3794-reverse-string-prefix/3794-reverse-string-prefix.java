class Solution {
    public String reversePrefix(String s, int k) {
        return rev(s,0,k-1);
    }
    private String rev(String s,int low,int high){
        char ch[]=s.toCharArray();
        while(low<high){
            char temp=ch[low];
            ch[low]=ch[high];
            ch[high]=temp;
            low++;
            high--;
        }
        return new String(ch);
    }
}