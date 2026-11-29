class Solution {
    public int trap(int[] height) {
        int l = 0, r = height.length - 1;
        int lMax = height[l], rMax = height[r];
        int capacity = 0;

        while(l < r) {
            if(lMax < rMax) {
                l++;
                lMax = Math.max(lMax, height[l]);
                capacity += lMax - height[l];
            }
            else {
                r--;
                rMax = Math.max(rMax, height[r]);
                capacity += rMax - height[r];
            }
        }

        return capacity;

    }
}
 