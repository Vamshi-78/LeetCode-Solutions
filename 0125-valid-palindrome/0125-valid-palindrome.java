class Solution {
    public boolean isPalindrome(String s) {
        // String filtered = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        // int n=filtered.length();
        // int left=0;
        // int right=n-1;
        // while(left < right){
        //     if(filtered.charAt(left)==filtered.charAt(right)){
        //         left++;
        //         right--;
        //     }
        //     else {
        //         return false;
        //     }
        // }
        // return true;

        int l=0;
        int r=s.length()-1;
        while(l<r){
            if(!Character.isLetterOrDigit(s.charAt(l))){
                l++;
            }
            else if(!Character.isLetterOrDigit(s.charAt(r))){
                r--;
            }
            else{
            if(Character.toLowerCase(s.charAt(l))==Character.toLowerCase(s.charAt(r))){
            l++;
            r--;
            }
            else
            return false;
            }
        }
        return true;
    }
}