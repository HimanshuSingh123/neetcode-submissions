class Solution {
    public int maxArea(int[] heights) {
        int p1 = 0;
        int p2 = heights.length - 1;
        int maxArea = 0;
        while(p1 < p2){

            int maxHeight = Math.min(heights[p1], heights[p2]);
            int maxRun = (p2 - p1) * maxHeight;

            if(maxRun > maxArea){
                maxArea = maxRun;
            }
            if(heights[p1] > heights[p2]){
                p2--;
            } else {
                p1++;
            }

        }

        return maxArea;
    }
}
