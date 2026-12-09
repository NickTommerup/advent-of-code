package aoc2026.day01;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Day01 {
    public static void main(String[] args) throws Exception {
        List<String> lines = Files.readAllLines(Path.of("aoc2026/day01/example.txt"));

        System.out.println("Part 1: " + part1(lines));
        System.out.println("Part 2: " + part2(lines));
    }

    static long part1(List<String> lines) {

        Map<Integer, Integer> idCount = new HashMap<>();
        for (String line : lines) {
            int id = Integer.parseInt(line);
            int count = idCount.getOrDefault(id, 0);
            idCount.put(id, count + 1);
        }
        List<Integer> mostCommon = new ArrayList<>();
        for (int key : idCount.keySet()) {
            mostCommon.add(key);
        }
        

        return 0;
    }

    static long part2(List<String> lines) {
        return 0;
    }
}