class Solution {
    public int longestConsecutive(int[] nums) {
        // if(nums.length==0)
        // return 0;
        // Arrays.sort(nums);
        // int l=1;
        // int c=1;
        // for(int i=1;i<nums.length;i++){
        //     if(nums[i]!=nums[i-1]){
        //         if(nums[i]==nums[i-1]+1){
        //         c++;
        //         }
        //         else{
        //           l=Math.max(l,c);
        //           c=1;
        //        }
        //     }
        // }
        // return Math.max(l,c);

        Set<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int maxLen=0;
        for(int num:set){
            if(!set.contains(num-1)){
                int current=num;
                int count=1;
                while(set.contains(current+1)){
                    current++;
                    count++;
                }
                maxLen=Math.max(maxLen,count);
            }
        }
        return maxLen;
    }
}