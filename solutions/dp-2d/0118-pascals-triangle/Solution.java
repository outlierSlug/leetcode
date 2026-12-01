import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            // Process the current row
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    // Every row starts and ends with a 1 (edges)
                    row.add(1);
                } else {
                    // Each non-edge cell is the sum of the two cells above it from the previous row
                    List<Integer> prev = result.get(i - 1);
                    row.add(prev.get(j - 1) + prev.get(j));
                }
            }
            result.add(row);
        }
        return result;
    }
}