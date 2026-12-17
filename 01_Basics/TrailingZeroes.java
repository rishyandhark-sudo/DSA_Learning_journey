class Solution {
    public static int trailingZeroes(int n) {
        // code here
        int c=0;
        while(n>=5){
            n=n/5;
            c=c+n;
        }
        return c;
    } 
}
