import aoc.Day;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

@SuppressWarnings("unused")
public class Day05 extends Day {

    @Override
    protected Long partOne(List<String> input) {
        List<Function<Integer, Integer>> buttons = new ArrayList<>();
        buttons.add(n -> n);
        buttons.add(n -> n * 10 + 1);
        buttons.add(n -> n * 6);
        buttons.add(n -> n * 10 + 8);
        buttons.add(n -> Integer.parseInt(Integer.toString(n).replace("0", "5")));
        buttons.add(n -> n / 3);
        buttons.add(n -> Integer.parseInt(Integer.toOctalString(n)));
        buttons.add(n -> n / 10);
        buttons.add(n -> Integer.parseInt(Integer.toString(n).replace("1", "9")));
        buttons.add(n -> n * 7);

        Set<Integer> seen = new HashSet<>();
        long sum = 0L;

        for (int i = 0; i < buttons.size(); ++i) {
            for (int j = 0; j < buttons.size(); ++j) {
                for (int k = 0; k < buttons.size(); ++k) {
                    int result = buttons.get(k).apply(buttons.get(j).apply(buttons.get(i).apply(0)));
                    if (!seen.contains(result)) {
                        seen.add(result);
                        sum += result;
                    }
                }
            }
        }

        return sum;
    }

    @Override
    protected Long partTwo(List<String> input) {
        List<Function<Integer, Integer>> buttons = new ArrayList<>();
        buttons.add(n -> n);
        buttons.add(n -> n * 10 + 1);
        buttons.add(n -> n * 6);
        buttons.add(n -> n * 10 + 8);
        buttons.add(n -> Integer.parseInt(Integer.toString(n).replace("0", "5")));
        buttons.add(n -> n / 3);
        buttons.add(n -> Integer.parseInt(Integer.toOctalString(n)));
        buttons.add(n -> n / 10);
        buttons.add(n -> Integer.parseInt(Integer.toString(n).replace("1", "9")));
        buttons.add(n -> n * 7);

        Set<Integer> seen = new HashSet<>();

        return (long) dfs(buttons, 0, seen);
    }

    int dfs(List<Function<Integer, Integer>> buttons, int value, Set<Integer> seen) {
        if (seen.contains(value)) {
            return 0;
        }
        seen.add(value);

        int sum = value;

        for (int i = 0; i < buttons.size(); ++i) {
            int next = buttons.get(i).apply(value);
            if (next <= 9999) {
                sum += dfs(buttons, next, seen);
            }
        }

        return sum;
    }

}
