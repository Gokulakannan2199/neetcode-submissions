class Solution {
    public int trap(int[] height) {
        int[] preMax = new int[height.length];
        int[] postMax = new int[height.length];
        int max = height[0], cap = 0;

        for(int i = 0; i < height.length; i++) {
            preMax[i] = max;
            max = Math.max(height[i], max);
        }

        max = height[height.length - 1];

        for(int i = height.length - 1; i >= 0; i--) {
            postMax[i] = max;
            max = Math.max(height[i], max);
        }

        for(int i = 0; i < height.length; i++) {
            int val = Math.min(preMax[i], postMax[i]) - height[i];
            if(val >= 0) cap += val;
        }

        return cap;

    }
}
