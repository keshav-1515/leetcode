class Solution {
    public int maxArea(int[] height) {
        int len = height.length;
        int max = 0;

        int i = 0;
        int j = len - 1;

        while (i < j) {
            int min = Math.min(height[i], height[j]);
            int ind = j - i;

            max = Math.max(max, ind * min);

            if (height[i] < height[j]) {
                i++;
            } else {
                j--;
            }
        }

        return max;
    }
}
