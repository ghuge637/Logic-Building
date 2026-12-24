class Solution {
    public boolean checkPerfectNumber(int num) {
        if (num <= 1) {
            return false;
        }

        int sum = 1;

        for (int divisor = 2; divisor <= num / divisor; divisor++) {
            if (num % divisor == 0) {
                sum += divisor;

                int pairedDivisor = num / divisor;
                if (pairedDivisor != divisor) {
                    sum += pairedDivisor;
                }
            }
        }

        return sum == num;
    }
}
