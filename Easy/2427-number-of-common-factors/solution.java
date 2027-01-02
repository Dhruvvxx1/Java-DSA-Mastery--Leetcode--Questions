class Solution {
    public int commonFactors(int a, int b) {
        int count = 0;
        int ld = Math.min(a,b);
        for(int i = 1; i<=ld; i++) {
         if(a% i ==0 && b% i ==0) {
            count++;
         }
        }
        return count;
    }
}
