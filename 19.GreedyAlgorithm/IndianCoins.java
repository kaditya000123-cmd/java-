import java.util.*;

public class IndianCoins {
    public static void main(String[] args) {

        Integer coins[] = {1, 2, 5, 10, 20, 50, 100, 500, 2000};

        Arrays.sort(coins, Comparator.reverseOrder());

        int amount = 590;
        int countOfCoins = 0;

        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < coins.length; i++) {

            while (coins[i] <= amount) {
                countOfCoins++;
                ans.add(coins[i]);
                amount -= coins[i];
            }
        }

        System.out.println("Total minimum coins used = " + countOfCoins);

        for (int coin : ans) {
            System.out.print(coin + " ");
        }
        System.out.println();
    }
}