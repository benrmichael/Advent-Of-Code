/*
 * Copyright 2026 ben29
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.brm.aoc2026;

import com.brm.aoc.core.AdventOfCodePuzzle;
import com.brm.aoc.core.Point2D;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Day 7: Lava Flows
 *
 * @author Ben Michael
 * @since 0.0.1
 */
public class Day07 extends AdventOfCodePuzzle {

    private final Map<String, Point2D> resolved = new HashMap<>();
    private final Map<String, Set<String>> instructions = new HashMap<>();

    public Day07() {
        readInput().forEach(line -> {
            int idx = line.indexOf(" ");
            String name = line.substring(0, idx);
            String instruction = line.substring(idx + 1);
            instructions.computeIfAbsent(name, _ -> new HashSet<>()).add(instruction);
        });
    }

    @Override
    public long solvePartOne() {
        Point2D loc = resolveLocation("SHOVEL");
        System.out.printf("SHOVEL is at (%d,%d)%n", loc.x(), loc.y());
        return -1L;
    }

    /** Resolves the location that has the given name */
    private Point2D resolveLocation(String name) {
        if (resolved.containsKey(name)) {
            return resolved.get(name);
        }

        Set<String> paths = instructions.get(name);
        if (paths == null) {
            return null;
        }

        Point2D point = null;
        for (String instruction : instructions.get(name)) {
            if (instruction.startsWith("is at")) {
                String[] s = instruction.substring(6).split(",");
                int x = Integer.parseInt(s[0]);
                int y = Integer.parseInt(s[1]);
                point = new Point2D(x, y);
            } else if (instruction.startsWith("is between")) {
                String[] s = instruction.substring(11).split(" and ");
                Point2D first = resolveLocation(s[0]);
                Point2D second = resolveLocation(s[1]);

                if (first != null && second != null) {
                    int x = (first.x() + second.x()) / 2;
                    int y = (first.y() + second.y()) / 2;
                    point = new Point2D(x, y);
                }
            } else {
                String s = instruction.substring(3);
                String offset = s.substring(0, s.indexOf(" "));
                String[] loc = offset.split(",");

                int dx = Integer.parseInt(loc[0]);
                int dy = Integer.parseInt(loc[1]);

                String offsetPoint = s.substring(s.lastIndexOf(' ') + 1);
                Point2D pivot = resolveLocation(offsetPoint);
                if (pivot != null) {
                    point = pivot.transform(dx, dy);
                }
            }
        }

        if (point != null) resolved.put(name, point);
        return point;
    }

    @Override
    public long solvePartTwo() {
        Point2D loc = resolveLocation("WVQVFB");
        System.out.printf("WVQVFB is at (%s)%n", loc);
        return -1L;
    }

    /** Solves this day's puzzles */
    static void main() {
        new Day07().solvePuzzles();
    }

    /*//---- interface Instruction -----------------------------------------

    *//** Represents a single instruction for the SHOVEL! *//*
    private sealed interface Instruction {

    }*/
}
