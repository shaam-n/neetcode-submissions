class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int l = 0;
        int r = 0;
        int count = 0;
        int n = nums.length;
        while(r < n){
            if(nums[r] == 0){
                while(l <= r){
                    l++;
                }
            }

            count = Math.max(count,r-l+1);
            r++;
        }

        return count;
    }
}