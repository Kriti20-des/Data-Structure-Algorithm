class Solution {
    public int removeDuplicates(int[] nums) {
        return solve(nums, 2);
    }

    public int solve(int[] nums, int k) {
        int i = 0;

        for (int num : nums) {

            if (i < k || num != nums[i - k]) {
                nums[i] = num;
                i++;
            }
        }
        return i;
    }
}