import java.util.*;

public class LTC118 {

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> pascalsTrinangle = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();

            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    List<Integer> prevRow = pascalsTrinangle.get(i - 1);
                    row.add(prevRow.get(j - 1) + prevRow.get(j));
                }
            }

            pascalsTrinangle.add(row);
        }

        return pascalsTrinangle;
    }

}
