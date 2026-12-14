import java.util.Arrays;

class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        int dp[][] = new int[m + 1][n + 1];

        for (int i = 0; i < m + 1; i++) {
            Arrays.fill(dp[i], -1);
        }

        return recur(word1, word2, m, n, dp);
    }

    public int recur(String w1, String w2, int m, int n, int dp[][]) {

        
        if (m == 0) {
            return n;
        }

        if (n == 0) {
            return m;
        }

     
        if (dp[m][n] != -1) {
            return dp[m][n];
        }

     
        if (w1.charAt(m - 1) == w2.charAt(n - 1)) {
            return dp[m][n] = recur(w1, w2, m - 1, n - 1, dp);
        }

        else {
            
            int k1 = recur(w1, w2, m - 1, n, dp) + 1;

            int k2 = recur(w1, w2, m, n - 1, dp) + 1;

            
            int k3 = recur(w1, w2, m - 1, n - 1, dp) + 1;

            return dp[m][n] = Math.min(k1, Math.min(k2, k3));
        }
    }
}