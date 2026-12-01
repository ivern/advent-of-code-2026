import aoc.Day;
import util.Counter;

import java.util.List;
import java.util.Map;

@SuppressWarnings("unused")
public class Day01 extends Day {

    @Override
    protected Long partOne(List<String> input) {
        Counter<Long> counter = new Counter<>();
        input.forEach(s -> counter.increment(Long.parseLong(s)));

        List<Map.Entry<Long, Integer>> sorted = counter.descending();

        return sorted.get(0).getKey() * sorted.get(1).getKey() * sorted.get(2).getKey();
    }

    @Override
    protected Long partTwo(List<String> input) {
        Counter<Long> counter = new Counter<>();
        input.forEach(s -> counter.increment(Long.parseLong(s)));

        List<Map.Entry<Long, Integer>> sorted = counter.ascending();

        return sorted.get(0).getKey() * sorted.get(1).getKey() * sorted.get(2).getKey();
    }

}
