import aoc.Day;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SuppressWarnings("unused")
public class Day06 extends Day {

    @Override
    protected Long partOne(List<String> input) {
        int[][] grid = buildGrid(input);
        return (long) grid[grid.length / 2][grid.length / 2];
    }

    @Override
    protected Long partTwo(List<String> input) {
        int[][] grid = buildGrid(input);
        int m = grid.length;

        for (int k = 0; k < 5; ++k) {
            int row1 = 0, col1 = 0, row2 = 0, col2 = 0, row3 = 0, col3 = 0, targetRow = 0, targetCol = 0;
            for (int i = 0; i < m; ++i) {
                for (int j = 0; j < m; ++j) {
                    if (grid[i][j] == 1) {
                        row1 = i;
                        col1 = j;
                    } else if (grid[i][j] == 2) {
                        row2 = i;
                        col2 = j;
                    } else if (grid[i][j] == 3) {
                        row3 = i;
                        col3 = j;
                    } else if (grid[i][j] == 2026) {
                        targetRow = i;
                        targetCol = j;
                    }
                }
            }

            int dr = 47 - row1;
            int dc = 30 - col1;

            // Check if the same delta would put 2/3 in the right spots
            if (row2 + dr == 29 && col2 + dc == 59 && row3 + dr == 56 && col3 + dc == 35) {
                System.out.println("Target coordinates: " + (targetRow + dr) + "," + (targetCol + dc));
                return -1L;
            }

            rotate(grid);
        }

        throw new RuntimeException("unable to find correct grid configuration");
    }

    // Rotate 90 degrees clockwise
    void rotate(int[][] grid) {
        transpose(grid);
        horizontalFlip(grid);
    }

    void transpose(int[][] grid) {
        int m = grid.length;
        for (int r = 0; r < m; ++r) {
            for (int c = r + 1; c < m; ++c) {
                swap(grid, r, c, c, r);
            }
        }
    }

    void horizontalFlip(int[][] grid) {
        int m = grid.length;
        for (int r = 0; r < m; ++r) {
            for (int c = 0; c < m / 2; ++c) {
                swap(grid, r, c, r, m - c - 1);
            }
        }
    }

    void verticalFlip(int[][] grid) {
        int m = grid.length;
        for (int c = 0; c < m; ++c) {
            for (int r = 0; r < m / 2; ++r) {
                swap(grid, r, c, m - r - 1, c);
            }
        }
    }

    void swap(int[][] grid, int r1, int c1, int r2, int c2) {
        int tmp = grid[r1][c1];
        grid[r1][c1] = grid[r2][c2];
        grid[r2][c2] = tmp;
    }

    int[][] buildGrid(List<String> input) {
        Map<Integer, Set<Integer>> neighbors = new HashMap<>();

        // Build complete adjacency lists
        for (String line : input) {
            String[] parts = line.split("-");
            int lhs = Integer.parseInt(parts[0]);
            String[] rhs = parts[1].split(",");

            for (String label : rhs) {
                int id = Integer.parseInt(label);
                neighbors.computeIfAbsent(lhs, _k -> new HashSet<>()).add(id);
                neighbors.computeIfAbsent(id, _k -> new HashSet<>()).add(lhs);
            }
        }

        // Find a corner (any light with exactly two neighbors)
        int start = neighbors.entrySet().stream()
                .filter(e -> e.getValue().size() == 2)
                .findFirst()
                .get()
                .getKey();

        // BFS to find the path to an adjacent corner
        Set<Integer> seen = new HashSet<>();
        Deque<BfsState> fringe = new ArrayDeque<>();
        List<Integer> edge = null;

        fringe.addLast(new BfsState(start, List.of(start)));
        while (!fringe.isEmpty()) {
            BfsState next = fringe.removeFirst();
            if (seen.contains(next.node())) {
                continue;
            }
            seen.add(next.node());

            Set<Integer> nextNeighbors = neighbors.get(next.node());
            if (next.node() != start && nextNeighbors.size() == 2) {
                edge = next.path();
                break;
            } else {
                for (Integer neighbor : nextNeighbors) {
                    fringe.addLast(next.append(neighbor));
                }
            }
        }

        // Prepare a suitable grid to lay out the lights
        int gridSize = (int) Math.sqrt(neighbors.size());
        assert gridSize * gridSize == neighbors.size();

        int[][] grid = new int[gridSize][];
        for (int i = 0; i < gridSize; ++i) {
            grid[i] = new int[gridSize];
        }

        // Fill out the grid
        Set<Integer> placed = new HashSet<>();
        for (int col = 0; col < gridSize; ++col) {
            grid[0][col] = edge.get(col);
            placed.add(grid[0][col]);
        }
        for (int row = 1; row < gridSize; ++row) {
            for (int col = 0; col < gridSize; ++col) {
                for (int light : neighbors.get(grid[row - 1][col])) {
                    if (!placed.contains(light)) {
                        grid[row][col] = light;
                        placed.add(light);
                    }
                }
            }
        }

        return grid;
    }

    record BfsState(int node, List<Integer> path) {
        BfsState append(int newNode) {
            List<Integer> newPath = new ArrayList<>(path);
            newPath.add(newNode);
            return new BfsState(newNode, newPath);
        }
    }

}
