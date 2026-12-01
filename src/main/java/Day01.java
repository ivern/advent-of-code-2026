import aoc.Day;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SuppressWarnings("unused")
public class Day01 extends Day {

    @Override
    protected Long partOne(List<String> input) {
        Map<Long, Long> histogram = new HashMap<>();

        for (var line : input) {
            histogram.merge(Long.parseLong(line), 1L, Long::sum);
        }

        var sorted = histogram.entrySet().stream()
                .sorted(Comparator.<Map.Entry<Long, Long>>comparingLong(Map.Entry::getValue).reversed())
                .toList();

        return sorted.get(0).getKey() * sorted.get(1).getKey() * sorted.get(2).getKey();
    }

    @Override
    protected Long partTwo(List<String> input) {
        Map<Long, Long> histogram = new HashMap<>();

        for (var line : input) {
            histogram.merge(Long.parseLong(line), 1L, Long::sum);
        }

        var sorted = histogram.entrySet().stream()
                .sorted(Comparator.comparingLong(Map.Entry::getValue))
                .toList();

        return sorted.get(0).getKey() * sorted.get(1).getKey() * sorted.get(2).getKey();
    }

}
