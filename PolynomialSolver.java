import java.io.FileReader;
import java.math.BigInteger;
import java.util.*;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class PolynomialSolver {

    public static void main(String[] args) {
        String filePath = "input.json"; // your JSON file
        try {
            JSONParser parser = new JSONParser();
            JSONObject obj = (JSONObject) parser.parse(new FileReader(filePath));

            JSONObject keys = (JSONObject) obj.get("keys");
            int n = ((Long) keys.get("n")).intValue();
            int k = ((Long) keys.get("k")).intValue();

            // Store x and y values
            List<BigInteger> xVals = new ArrayList<>();
            List<BigInteger> yVals = new ArrayList<>();

            for (int i = 1; i <= n && xVals.size() < k; i++) {
                String key = String.valueOf(i);
                if (!obj.containsKey(key)) continue;

                JSONObject root = (JSONObject) obj.get(key);
                int base = Integer.parseInt((String) root.get("base"));
                String value = (String) root.get("value");

                BigInteger x = BigInteger.valueOf(i);
                BigInteger y = new BigInteger(value, base);

                xVals.add(x);
                yVals.add(y);
            }

            BigInteger result = lagrangeInterpolationAtZero(xVals, yVals);
            System.out.println(result);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Lagrange interpolation at x = 0
    public static BigInteger lagrangeInterpolationAtZero(List<BigInteger> xVals, List<BigInteger> yVals) {
        BigInteger result = BigInteger.ZERO;
        int k = xVals.size();

        for (int i = 0; i < k; i++) {
            BigInteger xi = xVals.get(i);
            BigInteger yi = yVals.get(i);

            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;

            for (int j = 0; j < k; j++) {
                if (j == i) continue;
                BigInteger xj = xVals.get(j);

                numerator = numerator.multiply(xj.negate()); // -xj
                denominator = denominator.multiply(xi.subtract(xj)); // xi - xj
            }

            // term = yi * (numerator / denominator)
            BigInteger term = yi.multiply(numerator).divide(denominator);
            result = result.add(term);
        }

        return result;
    }
}

