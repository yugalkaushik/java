class Solution {

    long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        long l = 1;
        long r = 2000000000L;

        while(l < r) {
            long mid = l + (r - l) / 2;

            long count = mid/a + mid/b + mid/c
                       - mid/ab - mid/bc - mid/ac
                       + mid/abc;

            if(count >= n) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }

        return (int)l;
    }
}