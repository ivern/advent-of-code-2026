import aoc.Day;
import util.Coordinate;
import util.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

@SuppressWarnings("unused")
public class Day07 extends Day {

    @Override
    protected Long partOne(List<String> input) {
        Map<String, String[]> instructions = new HashMap<>();

        for (String line : input) {
            String[] parts = line.split(" ");
            instructions.put(parts[0], parts);
        }

        Map<String, Coordinate> coordinateCache = new HashMap<>();
        Coordinate coordinate = find("SHOVEL", instructions, coordinateCache);

        System.out.println("SHOVEL coordinates: " + coordinate.row() + "," + coordinate.col());

        return -1L;
    }

    Coordinate find(String location, Map<String, String[]> instructions, Map<String, Coordinate> coordinateCache) {
        if (coordinateCache.containsKey(location)) {
            return coordinateCache.get(location);
        }

        String[] instruction = instructions.get(location);

        if ("at".equals(instruction[2])) {
            String[] parts = instruction[3].split(",");
            Coordinate c = new Coordinate(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
            coordinateCache.put(location, c);
            return c;
        } else if ("between".equals(instruction[2])) {
            Coordinate c1 = find(instruction[3], instructions, coordinateCache);
            Coordinate c2 = find(instruction[5], instructions, coordinateCache);
            Coordinate c = new Coordinate((c1.row() + c2.row()) / 2, (c1.col() + c2.col()) / 2);
            coordinateCache.put(location, c);
            return c;
        } else if ("from".equals(instruction[3])) {
            Coordinate c = find(instruction[4], instructions, coordinateCache);
            String[] parts = instruction[2].split(",");
            c = new Coordinate(c.row() + Integer.parseInt(parts[0]), c.col() + Integer.parseInt(parts[1]));
            coordinateCache.put(location, c);
            return c;
        } else {
            throw new RuntimeException("invalid instruction");
        }
    }

    @Override
    protected Long partTwo(List<String> input) {
        Map<String, Location> locations = new TreeMap<>();

        for (String line : input) {
            String[] instruction = line.split(" ");

            if ("at".equals(instruction[2])) {
                String[] parts = instruction[3].split(",");

                locations.computeIfAbsent(instruction[0], Location::new)
                        .setPosition(new Coordinate(Integer.parseInt(parts[0]), Integer.parseInt(parts[1])));
            } else if ("between".equals(instruction[2])) {
                locations.computeIfAbsent(instruction[0], Location::new)
                        .getBetweens()
                        .add(new Pair<>(instruction[3], instruction[5]));
                locations.computeIfAbsent(instruction[3], Location::new)
                        .getAsides()
                        .add(new Pair<>(instruction[0], instruction[5]));
                locations.computeIfAbsent(instruction[5], Location::new)
                        .getAsides()
                        .add(new Pair<>(instruction[0], instruction[3]));
            } else if ("from".equals(instruction[3])) {
                String[] parts = instruction[2].split(",");

                locations.computeIfAbsent(instruction[0], Location::new)
                        .getOffsets()
                        .put(instruction[4], new Coordinate(Integer.parseInt(parts[0]), Integer.parseInt(parts[1])));
                locations.computeIfAbsent(instruction[4], Location::new)
                        .getOffsets()
                        .put(instruction[0], new Coordinate(-Integer.parseInt(parts[0]), -Integer.parseInt(parts[1])));
            }
        }

//        for (Location location : locations.values()) {
//            for (Pair<String, String> between : location.getBetweens()) {
//                Location lhs = locations.get(between.first());
//                Location rhs = locations.get(between.second());
//
//                if (lhs.getOffsets().containsKey(location.getLabel()) && !location.getOffsets().containsKey(rhs.getLabel())) {
//                    // this never triggers
//                    location.getOffsets().put(rhs.getLabel(), lhs.getOffsets().get(location.getLabel()));
//                    rhs.getOffsets().put(location.getLabel(), location.getOffsets().get(lhs.getLabel()));
//                }
//                if (rhs.getOffsets().containsKey(location.getLabel()) && !location.getOffsets().containsKey(lhs.getLabel())) {
//                    // this never triggers
//                    location.getOffsets().put(lhs.getLabel(), rhs.getOffsets().get(location.getLabel()));
//                    lhs.getOffsets().put(location.getLabel(), location.getOffsets().get(rhs.getLabel()));
//                }
//            }
//        }

        Set<String> unresolved = new HashSet<>(locations.keySet());
//        Set<String> unresolved = locations.entrySet().stream()
//                .filter(e -> !e.getValue().hasPosition())
//                .map(Map.Entry::getKey)
//                .collect(Collectors.toSet());
        boolean advanced;

        do {
            advanced = false;

            for (String label : unresolved) {
                Location location = locations.get(label);

                for (Map.Entry<String, Coordinate> offset : location.getOffsets().entrySet()) {
                    Location other = locations.get(offset.getKey());
                    if (other.hasPosition()) {
                        location.setPosition(new Coordinate(
                                other.getPosition().row() + offset.getValue().row(),
                                other.getPosition().col() + offset.getValue().col()));
                        advanced = true;
                    }
                }

                for (Pair<String, String> between : location.getBetweens()) {
                    Location lhs = locations.get(between.first());
                    Location rhs = locations.get(between.second());

                    if (lhs.hasPosition() && rhs.hasPosition()) {
                        location.setPosition(new Coordinate(
                                (lhs.getPosition().row() + rhs.getPosition().row()) / 2,
                                (lhs.getPosition().col() + rhs.getPosition().col()) / 2));
                        advanced = true;
                    }

                    for (Pair<String, String> aside : location.getAsides()) {
                        if (aside.first().equals(lhs.getLabel())) {
                            Location realLhs = locations.get(aside.second());

                        } else if (aside.first().equals(rhs.getLabel())) {

                        }
                    }
                }

                for (Pair<String, String> aside : location.getAsides()) {
                    Location center = locations.get(aside.first());
                    Location end = locations.get(aside.second());

                    if (center.hasPosition() && end.hasPosition()) {
                        location.setPosition(new Coordinate(
                                center.getPosition().row() + (center.getPosition().row() - end.getPosition().row()),
                                center.getPosition().col() + (center.getPosition().col() - end.getPosition().col())));
                        advanced = true;
                    }
                }
            }

            unresolved.removeIf(label -> locations.get(label).hasPosition());
        } while (!locations.get("X").hasPosition() && advanced);

        for (String s : unresolved) {
            Location loc = locations.get(s);
            if (loc.hasPosition()
                    || loc.getOffsets().keySet().stream().anyMatch(k -> locations.get(k).hasPosition())
                    || loc.getBetweens().stream().anyMatch(k -> locations.get(k.first()).hasPosition() && locations.get(k.second()).hasPosition())
                    || loc.getAsides().stream().anyMatch(k -> locations.get(k.first()).hasPosition() && locations.get(k.second()).hasPosition())) {
                int i = 0;
            }
        }

        for (Location loc : locations.values()) {
            if (!loc.hasPosition()) {
                continue;
            }

            if (loc.getOffsets().keySet().stream().anyMatch(k -> !locations.get(k).hasPosition())
                    || loc.getBetweens().stream().anyMatch(k -> locations.get(k.first()).hasPosition() ^ locations.get(k.second()).hasPosition())
                    || loc.getAsides().stream().anyMatch(k -> locations.get(k.first()).hasPosition() ^ locations.get(k.second()).hasPosition())
            ) {
                int i = 0;
            }
        }

        Coordinate result = locations.get("X").getPosition();
        if (result != null) {
            System.out.println("X coordinates: " + result.row() + "," + result.col());
        }

        return -1L;
    }

    class Location {
        private final String label;
        private Coordinate position;
        private final Map<String, Coordinate> offsets;
        private final List<Pair<String, String>> betweens;
        private final List<Pair<String, String>> asides;

        Location(String label) {
            this.label = label;
            this.offsets = new HashMap<>();
            this.betweens = new ArrayList<>();
            this.asides = new ArrayList<>();
        }

        public String getLabel() {
            return label;
        }

        public boolean hasPosition() {
            return position != null;
        }

        public Coordinate getPosition() {
            return position;
        }

        public Location setPosition(Coordinate position) {
            this.position = position;
            return this;
        }

        public Map<String, Coordinate> getOffsets() {
            return offsets;
        }

        public List<Pair<String, String>> getBetweens() {
            return betweens;
        }

        public List<Pair<String, String>> getAsides() {
            return asides;
        }
    }

}
