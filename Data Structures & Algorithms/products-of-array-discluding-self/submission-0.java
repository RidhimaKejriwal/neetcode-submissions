class Solution {
    public int[] productExceptSelf(int[] nums) {
        long prod = 1;
        int n = nums.length;
        int count = 0;
        for(int i=0; i<n; i++) {
            if(nums[i] == 0) {
                count++;
            }
            else {
                prod = prod * nums[i];
            }
        }

        int[] res = new int[n];
        for(int i=0; i<n; i++) {
            if((nums[i] == 0 && count > 1) || (nums[i] != 0 && count > 0)) {
                res[i] = 0;
            }
            else {
                int deno = nums[i] == 0 ? 1 : nums[i];
                res[i] = (int)(prod / deno);
            }
            
        }
        return res;
    }
}  
