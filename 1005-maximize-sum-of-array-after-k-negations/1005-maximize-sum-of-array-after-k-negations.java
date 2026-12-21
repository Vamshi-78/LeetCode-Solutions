class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        for(int i=0;i<nums.length&&nums[i]<0&&k>0;i++){
            nums[i]=nums[i]*(-1);
            k=k-1;
        }
        Arrays.sort(nums);
        if(k%2!=0){
            nums[0]=nums[0]*(-1);
        }
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        return sum;
    }
}