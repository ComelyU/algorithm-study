import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class SWEA24420 {

//    // Sort + Two Pointer
//    public static void main(String[] args) throws Exception {
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//        StringBuilder sb = new StringBuilder();
//
//        int T = Integer.parseInt(br.readLine().trim());
//        while (T-- > 0) {
//            StringTokenizer st = new StringTokenizer(br.readLine().trim());
//            int sizeA = Integer.parseInt(st.nextToken());
//            int sizeB = Integer.parseInt(st.nextToken());
//
//            int[] arrayA = new int[sizeA];
//            st = new StringTokenizer(br.readLine().trim());
//            for (int i = 0; i < sizeA; i++) {
//                arrayA[i] = Integer.parseInt(st.nextToken());
//            }
//            Arrays.sort(arrayA);
//
//            int[] arrayB = new int[sizeB];
//            st = new StringTokenizer(br.readLine().trim());
//            for (int i = 0; i < sizeB; i++) {
//                arrayB[i] = Integer.parseInt(st.nextToken());
//            }
//            Arrays.sort(arrayB);
//
//            int i = 0, j = 0, commonElementCount = 0;
//            while (i < sizeA && j < sizeB) {
//                if (arrayA[i] == arrayB[j]) {
//                    commonElementCount++;
//                    i++;
//                    j++;
//                } else if (arrayA[i] < arrayB[j]) {
//                    i++;
//                } else {
//                    j++;
//                }
//            }
//
//            char result = '?';
//            if (commonElementCount == sizeA && commonElementCount == sizeB) {
//                result = '=';
//            } else if (commonElementCount == sizeA) {
//                result = '<';
//            } else if (commonElementCount == sizeB) {
//                result = '>';
//            }
//
//            sb.append(result).append('\n');
//        }
//
//        System.out.print(sb);
//    }

    // HashSet
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim());
        while (T-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine().trim());
            int sizeSetA = Integer.parseInt(st.nextToken().trim());
            int sizeSetB = Integer.parseInt(st.nextToken().trim());

            Set<Integer> setA = new HashSet<>(sizeSetA);
            st = new StringTokenizer(br.readLine().trim());
            for (int i = 0; i < sizeSetA; i++) {
                setA.add(Integer.parseInt(st.nextToken().trim()));
            }

            Set<Integer> setB = new HashSet<>(sizeSetB);
            st = new StringTokenizer(br.readLine().trim());
            for (int i = 0; i < sizeSetB; i++) {
                setB.add(Integer.parseInt(st.nextToken().trim()));
            }

            char result = '?';
            if (setA.equals(setB)) {
                result = '=';
            } else if (setB.containsAll(setA)) {
                result = '<';
            } else if (setA.containsAll(setB)) {
                result = '>';
            }

            sb.append(result).append('\n');
        }

        System.out.print(sb);
    }

}
