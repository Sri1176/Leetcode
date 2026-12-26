class Solution {
    public int longestWPI(int[] hours) {
        int i = 0;
        int j = 0;
        int count = 0;
        int max = 0;
        int n = hours.length;

        while (i < n) {
            count = 0;
            j = i;

            while (j < n) {
                if (hours[j] > 8)
                    count++;
                else
                    count--;

                if (count > 0)
                    max = Math.max(max, j - i + 1);

                j++;
            }

            i++;
        }

        return max;
    }
}