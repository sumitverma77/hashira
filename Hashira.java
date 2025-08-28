
import java.io.*;
import java.math.BigInteger;
import java.util.*;
import org.json.JSONObject;

public class Hashira {

    public static BigInteger toDecimal(String value, int base) {
        return new BigInteger(value, base);
    }

    public static BigInteger lagrangeAtZero(List<Integer> xList, List<BigInteger> yList) {
        int k = xList.size();
        BigInteger c = BigInteger.ZERO;

        for (int i = 0; i < k; i++) {
            BigInteger term = yList.get(i);
            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;

            for (int j = 0; j < k; j++) {
                if (i == j) continue;
                numerator = numerator.multiply(BigInteger.valueOf(0).subtract(BigInteger.valueOf(xList.get(j))));
                denominator = denominator.multiply(BigInteger.valueOf(xList.get(i) - xList.get(j)));
            }
            term = term.multiply(numerator).divide(denominator);
            c = c.add(term);
        }

        return c;
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.out.println("Usage: java Hashira <testcase.json>");
            return;
        }

        String content = new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(args[0])));
        JSONObject obj = new JSONObject(content);

        JSONObject keys = obj.getJSONObject("keys");
        int n = keys.getInt("n");
        int k = keys.getInt("k");

        List<Integer> xList = new ArrayList<>();
        List<BigInteger> yList = new ArrayList<>();

        for (String key : obj.keySet()) {
            if (key.equals("keys")) continue;

            JSONObject root = obj.getJSONObject(key);
            int x = Integer.parseInt(key);
            int base = Integer.parseInt(root.getString("base"));
            String val = root.getString("value");

            BigInteger y = toDecimal(val, base);
            xList.add(x);
            yList.add(y);
        }

        List<Integer> xSub = new ArrayList<>();
        List<BigInteger> ySub = new ArrayList<>();
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < xList.size(); i++) indices.add(i);
        indices.sort(Comparator.comparingInt(i -> xList.get(i)));

        for (int i = 0; i < k; i++) {
            int idx = indices.get(i);
            xSub.add(xList.get(idx));
            ySub.add(yList.get(idx));
        }

        BigInteger c = lagrangeAtZero(xSub, ySub);
        System.out.println("Calculated c: " + c);
    }
}
