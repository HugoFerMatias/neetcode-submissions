class Solution {
    public int heightChecker(int[] heights) {
        int[] copyHeights = heights.clone();
        Arrays.sort(copyHeights);

        int count = 0;
        for(int i = 0; i < heights.length; i++) {
            if(heights[i] != copyHeights[i]) {
                count++;
            }
        }
        return count;
    }
}