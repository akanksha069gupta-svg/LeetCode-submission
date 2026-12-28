class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] visible = new boolean[n];
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int active = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];
            visible[i] = active > 0;
        }

        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!visible[i]) {
                count++;

                int pos = Math.min(i + 1, n - 1);

                for (int j = Math.max(0, pos - 1);
                     j <= Math.min(n - 1, pos + 1); j++) {
                    visible[j] = true;
                }
            }
        }

        return count;
    }
}