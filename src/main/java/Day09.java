import aoc.Day;
import util.DenseGrid;

import java.util.List;

@SuppressWarnings("unused")
public class Day09 extends Day {

    // Up, down, left, right. $ means no connection.
    static final char[] CONNECTIONS = new char[]{
            '$', // 0000
            '$', // 0001
            '$', // 0010
            '-', // 0011
            '$', // 0100
            'F', // 0101
            '7', // 0110
            '$', // 0111
            '$', // 1000
            'L', // 1001
            'J', // 1010
            '$', // 1011
            '|', // 1100
            '$', // 1101
            '$', // 1110
            '$', // 1111
    };

    @Override
    protected Long partOne(List<String> input) {
        DenseGrid<Character> board = DenseGrid.fromInput(input).get(0);

        boolean advanced;
        do {
            advanced = false;

            for (int row = 0; row < board.numRows(); ++row) {
                for (int col = 0; col < board.numCols(); ++col) {
                    if (board.get(row, col) != '.') {
                        continue;
                    }

                    char up = board.contains(row - 1, col) ? board.get(row - 1, col) : '#';
                    char dn = board.contains(row + 1, col) ? board.get(row + 1, col) : '#';
                    char lt = board.contains(row, col - 1) ? board.get(row, col - 1) : '#';
                    char rt = board.contains(row, col + 1) ? board.get(row, col + 1) : '#';

                    // Check if there's only one way the connection could possibly go
                    int options = 0;
                    if (up == '|' || up == 'F' || up == '7' || up == '.') options |= 0b1000;
                    if (dn == '|' || dn == 'J' || dn == 'L' || dn == '.') options |= 0b0100;
                    if (lt == '-' || lt == 'F' || lt == 'L' || lt == '.') options |= 0b0010;
                    if (rt == '-' || rt == 'J' || rt == '7' || rt == '.') options |= 0b0001;

                    if (CONNECTIONS[options] != '$') {
                        board.put(row, col, CONNECTIONS[options]);
                        advanced = true;
                    }

                    // Check if existing connections mean we need to place a connection here to maintain
                    // the two-connection property
                    options = 0;
                    if (up == '|' || up == 'F' || up == '7') options |= 0b1000;
                    if (dn == '|' || dn == 'J' || dn == 'L') options |= 0b0100;
                    if (lt == '-' || lt == 'F' || lt == 'L') options |= 0b0010;
                    if (rt == '-' || rt == 'J' || rt == '7') options |= 0b0001;

                    if (CONNECTIONS[options] != '$') {
                        board.put(row, col, CONNECTIONS[options]);
                        advanced = true;
                    }
                }
            }
        } while (advanced);

        return board.mapReduce(
                (grid, row, col) -> printTime(grid.get(row, col), row, col),
                Long::sum,
                0L);
    }

    @Override
    protected Long partTwo(List<String> input) {
        return 0L;
    }


    long printTime(char tile, int row, int col) {
        return (long) basePrintTime(tile) * positionFactor(row, col);
    }

    int basePrintTime(char tile) {
        return switch (tile) {
            case '.', '#' -> 0;
            case '|' -> 2;
            case '-' -> 3;
            case 'F' -> 5;
            case '7' -> 7;
            case 'L' -> 11;
            case 'J' -> 13;
            default -> throw new IllegalArgumentException("invalid tile type: " + tile);
        };
    }

    int positionFactor(int row, int col) {
        return 1 + row + col * 1000;
    }

}
