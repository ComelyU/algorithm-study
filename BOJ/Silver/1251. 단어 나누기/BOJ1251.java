import java.io.BufferedReader;
import java.io.InputStreamReader;

public class BOJ1251 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String originWord = br.readLine().trim();
        int length = originWord.length();
        String answerWord = null;

        for (int i = 1; i < length - 1; i++) {
            for (int j = i + 1; j < length; j++) {
                String part1 = originWord.substring(0, i);
                String part2 = originWord.substring(i, j);
                String part3 = originWord.substring(j);

                StringBuilder sb = new StringBuilder();
                sb.append(new StringBuilder(part1).reverse())
                    .append(new StringBuilder(part2).reverse())
                    .append(new StringBuilder(part3).reverse());

                String combinedWord = sb.toString();

                if (answerWord == null || combinedWord.compareTo(answerWord) < 0) {
                    answerWord = combinedWord;
                }
            }
        }

        System.out.println(answerWord);
    }

}
