package aoc2026.day01;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Day01 {
    public static void main(String[] args) throws Exception {
        List<String> lines = Files.readAllLines(Path.of("aoc2026/day01/input.txt"));

        System.out.println("Part 1: " + part1(lines));
        System.out.println("Part 2: " + part2(lines));
    }

    // Del 1: de tre MEST almindelige ID'er ganget sammen
    static long part1(List<String> lines) {
        Map<Integer, Integer> idCount = countIds(lines);

        // Læg alle de forskellige ID'er i en liste
        List<Integer> mostCommon = new ArrayList<>(idCount.keySet());

        // Sorter så det ID der optræder FLEST gange kommer først (b - a = faldende)
        mostCommon.sort((a, b) -> idCount.get(b) - idCount.get(a));

        return multiplyFirstThree(mostCommon);
    }

    // Del 2: de tre MINDST almindelige ID'er ganget sammen
    static long part2(List<String> lines) {
        Map<Integer, Integer> idCount = countIds(lines);

        List<Integer> leastCommon = new ArrayList<>(idCount.keySet());

        // Sorter så det ID der optræder FÆRREST gange kommer først (a - b = stigende)
        leastCommon.sort((a, b) -> idCount.get(a) - idCount.get(b));

        return multiplyFirstThree(leastCommon);
    }

    // Tæl hvor mange gange hvert ID optræder (bruges af både del 1 og del 2)
    static Map<Integer, Integer> countIds(List<String> lines) {
        Map<Integer, Integer> idCount = new HashMap<>();
        for (String line : lines) {
            if (line.isBlank()) continue; // spring tomme linjer over
            int id = Integer.parseInt(line.trim());
            int count = idCount.getOrDefault(id, 0);
            idCount.put(id, count + 1);
        }
        return idCount;
    }

    // Gang de tre første tal i listen sammen
    static long multiplyFirstThree(List<Integer> ids) {
        long result = 1;
        for (int i = 0; i < 3; i++) {
            result *= ids.get(i);
        }
        return result;
    }
}