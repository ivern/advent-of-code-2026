import aoc.Day;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SuppressWarnings("unused")
public class Day02 extends Day {

    @Override
    protected Long partOne(List<String> input) {
        String program = input.get(0);
        char current = 'r';
        long distance = 0;

        for (int i = 0; i < program.length(); ++i) {
            char next = program.charAt(i);
            distance += distance(current, next);
            current = next;
        }

        return distance;
    }

    @Override
    protected Long partTwo(List<String> input) {
        String program = input.get(0);

        char[] colors = "roygbv".toCharArray();
        Map<Character, Integer> waypoints = new HashMap<>();
        for (char color : colors) {
            waypoints.put(color, 0);
        }
        for (int i = 0; i < program.length(); ++i) {
            waypoints.merge(program.charAt(i), 1, Integer::sum);
        }
        int programLength = program.length();

        char current = 'r';
        long distance = 0;

        while (programLength-- > 0) {
            char next = current;
            while (waypoints.get(next) == 0) {
                int index = waypointIndex(next) - 1;
                if (index < 0) {
                    index += 6;
                }
                next = colors[index];
            }
            distance += distance(current, next);
            current = next;
            waypoints.merge(next, -1, Integer::sum);
        }

        return distance;
    }

    int distance(char current, char next) {
        int p1 = waypointIndex(current);
        int p2 = waypointIndex(next);

        if (p2 > p1) {
            return p2 - p1;
        } else {
            return p2 - p1 + 6;
        }
    }

    int waypointIndex(char waypoint) {
        return switch (waypoint) {
            case 'r' -> 0;
            case 'o' -> 1;
            case 'y' -> 2;
            case 'g' -> 3;
            case 'b' -> 4;
            case 'v' -> 5;
            default -> throw new RuntimeException();
        };
    }

}
