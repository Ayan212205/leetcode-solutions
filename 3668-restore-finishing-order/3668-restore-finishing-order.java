class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        int ans[]=new int[friends.length];
        int k=0;
        for(int numO:order){
            for(int numF:friends){
                if(numO==numF){
                    ans[k++]=numO;
                }
            }
        }
        return ans;
    }
}