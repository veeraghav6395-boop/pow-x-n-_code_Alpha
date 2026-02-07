class Solution {
    public double myPow(double x, int n) {
        if (n == 0) return 1;

        long p = n;   // to safely handle edge case
        if (p < 0) {
            x = 1 / x;
            p = -p;
        }

        return power(x, p);
    }

    private double power(double x, long p) {
        if (p == 1) return x;

        double result = power(x, p / 2);

        result = result * result;

        if (p % 2 != 0) {
            result *= x;
        }

        return result;
    }
}
