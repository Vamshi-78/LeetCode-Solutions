class Solution {
    public int secondHighest(String s) {
        s=s.replaceAll("[^0-9]","");
        if(s.length()<=1)
        return -1;
        int[] arr=new int[s.length()];
        for(int i=0;i<s.length();i++){
            arr[i]=s.charAt(i)-'0';
        }
        Arrays.sort(arr);
        int max=arr[arr.length-1];
        int secmax=arr[arr.length-1];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<max)
            secmax=arr[i];
        }
        if(secmax==max)
        return -1;
        else
        return secmax;
    }
}