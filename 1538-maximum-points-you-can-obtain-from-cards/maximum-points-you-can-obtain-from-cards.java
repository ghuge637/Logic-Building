class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int max = 0, sleft = 0, sright = 0;

        for(int i=0;i<k;i++){
            sleft += cardPoints[i];
        }
        max = sleft;

        int l = cardPoints.length-1;
        for(int i=k-1; i>=0; i--){
            sleft -= cardPoints[i];
            sright += cardPoints[l];
            l = l - 1;
            max = Math.max(max,sleft+sright);
        }

        return max;
    }
}