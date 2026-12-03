class Solution {
    static int closestNumber(int n, int m) {
        // code here
        int l=n;
        int r=n;
        while(l%m!=0){
            l--;
        }
        while(r%m!=0){
            r++;
        }
        if(n-l<r-n){
            return l;
        }
        
        if(n-l==r-n){
            return Math.abs(l)>Math.abs(r)? l: r;
        }
        return r;
    }
}
