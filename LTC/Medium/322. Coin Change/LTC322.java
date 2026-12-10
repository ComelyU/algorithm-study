import java.util.*;

public class LTC322 {

    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        int maxCoinCount = amount + 1;

        Arrays.fill(dp, maxCoinCount);
        dp[0] = 0; // 0 coins are needed to make an amount of 0

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (i >= coin) { // i - coin >= 0
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }

}
