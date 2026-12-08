class Solution {
    public int maxArea(int[] height) {
        int len = height.length;
        int max = -99;
        for(int i=0;i<len;i++)
        {
            for(int j=i;j<len;j++)
            {
                int min=0;
                if(height[i] < height[j])
                {
                    min = height[i];
                }
                else min = height[j];
                int ind = j-i;
                if(max<ind*min)
                {
                    max = ind*min;
                }
            }
        }
        return max;
        
    }
}
