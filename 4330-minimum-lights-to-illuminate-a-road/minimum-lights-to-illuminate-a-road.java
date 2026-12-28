class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark existing bulb coverage
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int count = 0;
        int coverage = 0;
        int i = 0;

        while (i < n) {
            coverage += diff[i];

            if (coverage > 0) {
                i++;
            } else {
                count++;

                int pos = Math.min(i + 1, n - 1);
                int right = Math.min(n - 1, pos + 1);

                // Skip positions covered by new bulb
                while (i < right) {
                    i++;
                    coverage += diff[i];
                }

                i++;
            }
        }

        return count;
    }
}

