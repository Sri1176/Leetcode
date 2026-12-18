class Solution {
    public boolean prime(int n) {
        if(n < 2) return false;

        for(int j = 2; j * j <= n; j++) {
            if(n % j == 0) return false;
        }
        return true;
    }

    public long splitArray(int[] nums) {
        long sum1 = 0, sum2 = 0;

        for(int i = 0; i < nums.length; i++) {
            if(prime(i))
                sum1 += nums[i];
            else
                sum2 += nums[i];
        }

        return Math.abs(sum1 - sum2);
    }
}