
import java.util.*;

class Solution {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {

        Map<Integer, boolean[]> map = new HashMap<>();

        // Store reserved seats row-wise
        for (int[] seat : reservedSeats) {
            int row = seat[0];
            int col = seat[1];

            map.putIfAbsent(row, new boolean[11]);
            map.get(row)[col] = true;
        }

        // Initially assume 2 groups in every row
        int ans = 2 * n;

        // Check only rows having reserved seats
        for (boolean[] seats : map.values()) {

            boolean left = true;
            boolean middle = true;
            boolean right = true;

            for (int i = 2; i <= 5; i++) {
                if (seats[i]) left = false;
            }

            for (int i = 4; i <= 7; i++) {
                if (seats[i]) middle = false;
            }

            for (int i = 6; i <= 9; i++) {
                if (seats[i]) right = false;
            }

            int groups = 0;

            if (left && right) {
                groups = 2;
            }
            else if (left || middle || right) {
                groups = 1;
            }

            // Replace assumed 2 groups with actual groups
            ans -= (2 - groups);
        }

        return ans;
    }
}
