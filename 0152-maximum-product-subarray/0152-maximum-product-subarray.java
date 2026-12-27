class Solution {
    public int maxProduct(int[] nums) {
        // int maxP=Integer.MIN_VALUE;
        // for(int i=0;i<nums.length;i++){
        //     int product=1;
        //     for(int j=i;j<nums.length;j++){
        //         product*=nums[j];
        //         maxP=Math.max(maxP,product);
        //     }
        // }
        // return maxP;

        int currMax=nums[0];
        int currMin=nums[0];
        int maxP=nums[0];
        for(int i=1;i<nums.length;i++){
            int max=Math.max(nums[i],Math.max(currMax*nums[i],currMin*nums[i]));
            int min=Math.min(nums[i],Math.min(currMax*nums[i],currMin*nums[i]));
            currMax=max;
            currMin=min;
            maxP=Math.max(maxP,currMax);
        }
        return maxP;
    }
}