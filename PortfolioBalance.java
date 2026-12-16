
import java.util.Arrays;

public class PortfolioBalance {

    public static double[] computeDailyBalances(double initialCapital, double[] factors) {

        double[] balances = factors.clone();
        Arrays.parallelPrefix(balances, (a, b) -> a * b);
        for (int i = 0; i < balances.length; i++) {
            balances[i] = balances[i] * initialCapital;
        }
        boolean valid = Arrays.stream(balances)
                              .allMatch(Double::isFinite);

        if (!valid) {
            throw new ArithmeticException("Balance contains non-finite values");
        }
        return balances;
    }

    public static void main(String[] args) {
        double initialCapital = 1000.0;
        double[] factors = {1.01, 0.99, 1.02};
        double[] result = computeDailyBalances(initialCapital, factors);
        System.out.println("Daily Balances:");
        System.out.println(Arrays.toString(result));
    }
}
