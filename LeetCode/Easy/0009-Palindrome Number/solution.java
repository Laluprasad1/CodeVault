class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }
        int temp = x;
        int reversed = 0;
        while(x != 0){
            int digit = x%10;
            reversed = reversed*10 + digit;
            x /= 10;
        }
        if(temp == reversed || temp == reversed/10) return true;
        return false;
    }
}