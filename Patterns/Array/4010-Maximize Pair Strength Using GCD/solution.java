class Solution {
    public long maxPairStrength(int[] nums) {
        long max = Long.MIN_VALUE;
        for(int i=0; i<nums.length; i++){
            for(int j=i+1; j<nums.length; j++){
                int gcd = gcdOfTwo(nums[i], nums[j]);
                long res = ((long) nums[i]*nums[j]) / ((long)gcd*gcd);
                max = Math.max(max, res);
            }
        }
        return max;
    }
    static int gcdOfTwo(int a, int b){
        while(b != 0){
            int t = b;
            b = a%b;
            a = t;
        }
        return a;
    }
}