class Solution {
    public static int gcd(int a, int b) {
        // code here
        int x=a;
        int y=b;
        int temp=0;
        while(y!=0){
            temp=y;
            y=x%y;
            x=temp;
        }
        return x;
    }
}
