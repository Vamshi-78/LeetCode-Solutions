// class Solution {
//     public int fib(int n) {
//      int a=0;
//      int b=1;
//      for(int i=0;i<n;i++){
//         int c=a+b;
//         a=b;
//         b=c;
//      }   
//      return a;
//     }
// }

// class Solution {
//     public int fib(int n) {
//         if(n<=1)
//         return n;
//         int[] dp=new int[n+1];
//         dp[0]=0;
//         dp[1]=1;
//         for(int i=2;i<=n;i++){
//             dp[i]=dp[i-1]+dp[i-2];
//         }
//         return dp[n];
//     }
// }

class Solution {
    int f(int n){
        if(n<=0)
        return 0;
        if(n==1)
        return 1;
        return f(n-1)+f(n-2);
    }
    public int fib(int n) {
        return f(n);
    }
}