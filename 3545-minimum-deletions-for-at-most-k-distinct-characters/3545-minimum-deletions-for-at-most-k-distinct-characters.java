
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        ArrayList<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        if (list.size() <= k) {
            return 0;
        }

        Collections.sort(list);

        int ans = 0;
        int remove = list.size() - k;

        for (int i = 0; i < remove; i++) {
            ans += list.get(i);
        }

        return ans;
    }
}
