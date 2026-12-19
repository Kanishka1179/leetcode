
class Solution {
    public boolean isSameAfterReversals(int num) {
        int rev = 0, temp = num;

        while (temp > 0) {
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }

        int rev2 = 0;

        while (rev > 0) {
            rev2 = rev2 * 10 + rev % 10;
            rev /= 10;
        }

        return rev2 == num;
    }
}
