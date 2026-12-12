class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n=nums.length;
        int curMax=0,MaxSum=Integer.MIN_VALUE;
        int curMin=0,MinSum=Integer.MAX_VALUE;
        int totalSum=0;
        for(int num:nums){
            curMax=Math.max(num,curMax+num);
            MaxSum=Math.max(MaxSum,curMax);

            curMin=Math.min(num,curMin+num);
            MinSum=Math.min(curMin,MinSum);

            totalSum+=num;
        }
        if(MaxSum <0){
            return MaxSum;
        }
         return Math.max(MaxSum,totalSum-MinSum);
    }
}