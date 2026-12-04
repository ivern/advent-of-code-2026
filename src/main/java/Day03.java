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
        DenseGrid<Character> map = DenseGrid.fromInput(input).get(0);
        long count = 0L;

        for (int r1 = 0; r1 < map.numRows(); ++r1) {
            for (int c1 = 0; c1 < map.numCols() - 1; ++c1) {
                if (map.get(r1, c1) == '.') {
                    continue;
                }

                for (int r2 = r1; r2 < map.numRows(); ++r2) {
                    for (int c2 = c1 + 1; c2 < map.numCols(); ++c2) {
                        if (map.get(r2, c2) == '.') {
                            continue;
                        }

                        int dr = r2 - r1;
                        int dc = c2 - c1;
                        if (r2 + dc >= map.numRows() || r1 + dc >= map.numRows() || c2 - dr >= map.numCols() || c1 - dr < 0) {
                            continue;
                        }

                        if (map.get(r2 + dc, c2 - dr) == '#' && map.get(r1 + dc, c1 - dr) == '#') {
                            ++count;
                        }
                    }
                }
            }
        }

        return count;
    }

}
