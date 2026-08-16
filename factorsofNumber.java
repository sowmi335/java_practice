class Solution {
    static int countFactors(int n) {
        // code here
        int c=0;
        for(int i=1;i<=n/i;i++){
            if(n%i==0){
                int rem=n/i;
               if(i==rem){
                c=c+1;
               }
                else
                c=c+2;
            }
        }
        return c;
    }
}
