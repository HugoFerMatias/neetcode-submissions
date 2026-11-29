/*
[1,1,4,2,1,3]
[0,3,1,1,1]
*/

class Solution {
    public int heightChecker(int[] heights) {
        int[] countHeight = new int[101];

        for(int num: heights) {
            countHeight[num]++;
        }

        int[] expected = new int[heights.length];
        int j = 0;
        for(int i = 1; i < countHeight.length; i++) {
            int freq = countHeight[i]; 
            for(int count = 0; count < freq; count++) {
                expected[j] = i;
                j++;
            }
        }

        int result = 0;
        for(int x = 0; x < expected.length; x++) {
            if(expected[x] != heights[x]) result++;
        }
        
        return result;
    }
}