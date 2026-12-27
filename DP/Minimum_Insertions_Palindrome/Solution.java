package DP.Minimum_Insertions_Palindrome;


class Solution {

    public int minInsertions(String s) {

        int n = s.length();

        int[][] dp = new int[n][n];

        // Process smaller substrings first
        for (int len = 2; len <= n; len++) {

            for (int i = 0; i + len <= n; i++) {

                int j = i + len - 1;

                if (s.charAt(i) == s.charAt(j)) {

                    dp[i][j] = dp[i + 1][j - 1];

                } else {

                    dp[i][j] = 1 + Math.min(
                        dp[i + 1][j],
                        dp[i][j - 1]
                    );
                }
            }
        }

        return n == 0 ? 0 : dp[0][n - 1];
    }
}

