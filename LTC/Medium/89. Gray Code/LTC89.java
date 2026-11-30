import java.util.*;

public class LTC89 {

    // Bitwise Manipulation. Formula is ( i ^ (i >> 1) )
    public List<Integer> grayCode(int n) {
        List<Integer> result = new ArrayList<>();
        int totalElements = 1 << n; // 2 ^ n

        for (int i = 0; i < totalElements; i++) {
            result.add(i ^ (i >> 1));
        }

        return result;
    }

//    // Reflect-and-Prefix (Iterative)
//    public List<Integer> grayCode(int n) {
//        List<Integer> result = new ArrayList<>();
//        result.add(0);
//
//        for (int i = 0; i < n; i++) {
//            int addOn = 1 << i;
//
//            for (int j = result.size() - 1; j >= 0; j--) {
//                result.add(result.get(j) + addOn);
//            }
//        }
//
//        return result;
//    }

}
