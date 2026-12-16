class Solution {
    public boolean armstrongNumber(int n) {
        // code here
        int c=0;
        int m=n;
        int l=0;
        while(m>0){
            m=m/10;
            c++;
        }
        m=n;
        int res=0;
        while(m>0){
            l=m%10;
            m=m/10;
            l=(int)Math.pow(l,c);
            res+=l;
        }
        return (res==n);
    }
}
