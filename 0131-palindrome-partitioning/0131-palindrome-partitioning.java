class Solution {
    public List<List<String>> partition(String s) {
        int n=s.length();
        List<List<String>> result=new ArrayList<>();
        List<String> curr=new ArrayList<>();
        backTrack(s,0,curr,result);
        return result;
    }
    private void backTrack(String s,int idx,List<String>curr,List<List<String>>result){
        int n=s.length();
        if(idx==n){
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i=idx;i<n;i++){
            if(checkPal(s,idx,i)){
                curr.add(s.substring(idx,i+1));
                backTrack(s,i+1,curr,result);
                curr.remove(curr.size()-1);
            }
        }
    }
    private boolean checkPal(String str,int low,int high){
        while(low<high){
            if(str.charAt(low)!=str.charAt(high)){
                return false;
            }
            low++;
            high--;
        }
        return true;
    }
}