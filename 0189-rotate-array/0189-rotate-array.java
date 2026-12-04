class Solution {
    public void rotate(int[] nums, int k) {

        int x = k % nums.length;

       
        for (int i = 0, j = nums.length - 1; i < j; i++, j--) {
            nums[i] = (nums[i] + nums[j]) - (nums[j] = nums[i]);
        }

        
        for (int i = 0, j = x - 1; i < j; i++, j--) {
            nums[i] = (nums[i] + nums[j]) - (nums[j] = nums[i]);
        }

        
        for (int i = x, j = nums.length - 1; i < j; i++, j--) {
            nums[i] = (nums[i] + nums[j]) - (nums[j] = nums[i]);
        }
    }
}