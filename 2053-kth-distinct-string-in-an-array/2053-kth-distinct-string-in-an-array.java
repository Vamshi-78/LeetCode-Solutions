class Solution {
    public String kthDistinct(String[] arr, int k) {
        Set<String> set=new HashSet<>();
        List<String> list=new ArrayList<>();
        for(String s:arr){
            if(!set.contains(s))
            set.add(s);
            else
            list.add(s);
        }
        set.removeAll(list);
        for(int i=0;i<arr.length;i++){
            if(set.contains(arr[i]))
            k--;
            if(k==0)
            return arr[i];
        }
        return "";
    }
}