class Solution {
    public int countDigits(int num) {
        int ans = 0;
        int temp = num;
        while(temp != 0){
            int ld = temp % 10;
            temp /= 10;
            if(num % ld == 0) 
            ans++;
        }
        return ans;
    }
}
