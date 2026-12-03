import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[][] id = new int[nums.length][2];

        for (int i = 0; i < nums.length; i++) {
            id[i][0] = nums[i];
            id[i][1] = i;
        }

        Arrays.sort(id, Comparator.comparingInt(a -> a[0]));

        int l = 0;
        int r = nums.length - 1;

        while (l < r) {
            if (id[l][0] + id[r][0] == target) {
                return new int[] {id[l][1], id[r][1]};
            }

            if (id[l][0] + id[r][0] < target) {
                l++;
            }

            if (id[l][0] + id[r][0] > target) {
                r--;
            }
        }

        return new int[] {};
    }
}
