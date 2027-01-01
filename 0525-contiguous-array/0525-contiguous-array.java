class Solution {
    public int findMaxLength(int[] nums) {
        // int[] converted=new int[nums.length];
        // int[] preSum=new int[nums.length];
        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]==0)
        //     converted[i]=-1;
        //     else
        //     converted[i]=1;
        // }
        // preSum[0]=converted[0];
        // for(int i=1;i<nums.length;i++){
        //     preSum[i]=preSum[i-1]+converted[i];
        // }
        // int max=0;
        // HashMap<Integer,Integer> map=new HashMap<>();
        // map.put(0,-1);
        // for(int i=0;i<nums.length;i++){
        //     if(map.containsKey(preSum[i])){
        //     int length=i-map.get(preSum[i]);
        //     max=Math.max(max,length);
        //     }
        //     else
        //     map.put(preSum[i],i);
        // }
        // return max;

        int sum=0;
        int max=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);

        for(int i=0;i<nums.length;i++){
            if(nums[i]==0)
            sum--;
            else
            sum++;
        
            if(map.containsKey(sum)){
                int length=i-map.get(sum);
                max=Math.max(length,max);
            }
            else
            map.put(sum,i);
        }
        return max;
    }
}