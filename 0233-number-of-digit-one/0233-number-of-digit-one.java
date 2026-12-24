class Solution {
    public int countDigitOne(int n) {
        int one = 0;
        for(long i=1;i<=n;i*=10){
            one += (n/i + 8) / 10*i + (n/i % 10 == 1 ? n%i + 1 :0);
            
        }
        return one;
    }
}