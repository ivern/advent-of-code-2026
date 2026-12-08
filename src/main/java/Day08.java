import aoc.Day;

import java.util.List;

@SuppressWarnings("unused")
public class Day08 extends Day {

    @Override
    protected Long partOne(List<String> input) {
        String seed = input.get(0).split(" ")[1];
        int passwordStart = Integer.parseInt(input.get(1).split(" ")[2]);
        int passwordLength = Integer.parseInt(input.get(2).split(" ")[2]);

        int n = 1;
        while (seed.length() <= passwordStart + passwordLength) {
            String sub = seed.substring(n - 1, 2 * n - 1);
            for (int i = sub.length() - 1; i >= 0; --i) {
                seed += sub.charAt(i);
            }
            ++n;
        }

        System.out.println("Password: "  + seed.substring(passwordStart - 1, passwordStart + passwordLength - 1));

        return -1L;
    }

    @Override
    protected Long partTwo(List<String> input) {
        return 0L;
    }

}
