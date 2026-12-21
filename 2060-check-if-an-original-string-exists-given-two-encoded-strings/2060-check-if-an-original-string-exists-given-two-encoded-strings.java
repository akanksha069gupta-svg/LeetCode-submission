import java.util.*;

class Solution {
    Set<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);

        // Process digits in s1
        int num = 0;

        for (int k = i; k < Math.min(i + 3, n); k++) {
            if (!Character.isDigit(s1.charAt(k))) {
                break;
            }

            num = num * 10 + (s1.charAt(k) - '0');

            if (dfs(s1, s2, k + 1, j, diff + num)) {
                return true;
            }
        }

        // Process digits in s2
        num = 0;

        for (int k = j; k < Math.min(j + 3, m); k++) {
            if (!Character.isDigit(s2.charAt(k))) {
                break;
            }

            num = num * 10 + (s2.charAt(k) - '0');

            if (dfs(s1, s2, i, k + 1, diff - num)) {
                return true;
            }
        }

        // Match character from s1
        if (diff < 0 && i < n && Character.isLetter(s1.charAt(i))) {
            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                return true;
            }
        }

        // Match character from s2
        if (diff > 0 && j < m && Character.isLetter(s2.charAt(j))) {
            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                return true;
            }
        }

        // Match both characters
        if (diff == 0 && i < n && j < m &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j)) &&
            s1.charAt(i) == s2.charAt(j)) {

            if (dfs(s1, s2, i + 1, j + 1, 0)) {
                return true;
            }
        }

        return false;
    }
}