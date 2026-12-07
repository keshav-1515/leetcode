class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] left = new int[nums.length];
        int[] right = new int[nums.length];
        int l = 1, r = 1;

        for (int i = 0; i < nums.length; i++) {
            left[i] = l;
            right[nums.length - i - 1] = r;
            l = l * nums[i];
            r = r * nums[nums.length - i - 1];
        }

        int[] ans = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            ans[i] = left[i] * right[i];
        }

        return ans;
    }
}
