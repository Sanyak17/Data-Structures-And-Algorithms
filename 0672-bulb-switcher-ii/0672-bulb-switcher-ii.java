import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 3);

        Set<Integer> set = new HashSet<>();
        set.add(0);

        int mask1 = (1 << n) - 1;

        for (int i = 0; i < presses; i++) {
            Set<Integer> temp = new HashSet<>();

            for (int mask : set) {
                temp.add(mask ^ mask1);
                temp.add(mask ^ (0b010101 & mask1));
                temp.add(mask ^ (0b101010 & mask1));
                temp.add(mask ^ (0b001001 & mask1));
            }

            set = temp;
        }

        return set.size();
    }
}