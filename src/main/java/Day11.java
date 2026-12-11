import aoc.Day;

import java.util.List;

@SuppressWarnings("unused")
public class Day11 extends Day {

    @Override
    protected Long partOne(List<String> input) {
        long acc = 2026L;

        for (String line : input) {
            if (line.contains("if")) {
                String[] condition = line.split(" if ")[1].split(" ");
                long n = Long.parseLong(condition[2]);
                if (condition[1].equals("<") && acc >= n || condition[1].equals(">") && acc <= n) {
                    continue;
                }
            }

            String[] parts = line.split(" ");
            if (parts[2].equals("acc")) {
                long n = Long.parseLong(parts[4]);
                acc = acc + n;
            } else {
                long n = Long.parseLong(parts[2]);
                acc = n - acc;
            }
        }

        return acc;
    }

    @Override
    protected Long partTwo(List<String> input) {
        return 0L;
    }

}
