import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigInteger;

public class JUNGOL1038 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // BigInteger, BigDecimal, String 풀이 가능

        BigInteger num1 = new BigInteger(br.readLine().trim());
        String op = br.readLine().trim(); // char도 가능
        BigInteger num2 = new BigInteger(br.readLine().trim());

        if (op.equals("+")) {
            System.out.println(num1.add(num2));
        } else if (op.equals("*")) {
            System.out.println(num1.multiply(num2));
        }
    }

}
