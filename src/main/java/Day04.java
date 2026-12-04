import aoc.Day;

import java.util.Arrays;
import java.util.List;

@SuppressWarnings("unused")
public class Day04 extends Day {

    @Override
    protected Long partOne(List<String> input) {
        long count = 0L;

        for (String code : input) {
            for (int i = 1; i <= code.length(); ++i) {
                char[] buffer = new char[i];
                Arrays.fill(buffer, '?');
                boolean stop = false;

                for (int j = 0; j < code.length() && !stop; j += i) {
                    for (int k = 0; k < i && !stop; ++k) {
                        int p = j + k;
                        if (p >= code.length()) {
                            break;
                        }
                        int m = p % i;

                        if (buffer[m] == '?') {
                            buffer[m] = code.charAt(p);
                        } else if (buffer[m] == code.charAt(p) || code.charAt(p) == '?') {
                            continue;
                        } else {
                            stop = true;
                        }
                    }
                }

                if (!stop) {
                    count += i;
                    break;
                }
            }
        }

        return count;
    }

    @Override
    protected Long partTwo(List<String> input) {
        String code = String.join("", input);
        long count = 0L;

        for (int i = 1; i <= code.length(); ++i) {
            char[] buffer = new char[i];
            Arrays.fill(buffer, '?');
            boolean stop = false;

            for (int j = 0; j < code.length() && !stop; j += i) {
                for (int k = 0; k < i && !stop; ++k) {
                    int p = j + k;
                    if (p >= code.length()) {
                        break;
                    }
                    int m = p % i;

                    if (buffer[m] == '?') {
                        buffer[m] = code.charAt(p);
                    } else if (buffer[m] == code.charAt(p) || code.charAt(p) == '?') {
                        continue;
                    } else {
                        stop = true;
                    }
                }
            }

            if (!stop) {
                count += i;
                break;
            }
        }

        return count;
    }

}
