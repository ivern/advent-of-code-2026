import aoc.Day;
import util.DenseGrid;

import java.util.List;

@SuppressWarnings("unused")
public class Day03 extends Day {

    @Override
    protected Long partOne(List<String> input) {
        DenseGrid<Character> map = DenseGrid.fromInput(input).get(0);
        long count = 0L;

        for (int row = 0; row < map.numRows(); ++row) {
            for (int c1 = 0; c1 < map.numCols() - 1; ++c1) {
                if (map.get(row, c1) == '.') {
                    continue;
                }

                for (int c2 = c1 + 1; c2 < map.numCols(); ++c2) {
                    if (map.get(row, c2) == '.') {
                        continue;
                    }

                    int size = c2 - c1;
                    if (row + size >= map.numRows()) {
                        continue;
                    }

                    if (map.get(row + size, c1) == '#' && map.get(row + size, c2) == '#') {
                        ++count;
                    }
                }
            }
        }

        return count;
    }

    @Override
    protected Long partTwo(List<String> input) {
        return 0L;
    }

}
