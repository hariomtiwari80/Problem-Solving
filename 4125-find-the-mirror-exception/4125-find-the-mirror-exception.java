import java.util.HashSet;
import java.util.Set;

class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }

        for (int x : numSet) {
            int rev = reverseNumber(x);
            if (!numSet.contains(rev)) {
                return x;
            }
        }

        return -1;
    }

    private int reverseNumber(int n) {
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        return rev;
    }
}