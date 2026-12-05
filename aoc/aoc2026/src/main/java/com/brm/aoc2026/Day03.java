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

import java.awt.Point;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Day 3: Foggy Forest
 *
 * @author Ben Michael
 * @since 0.0.1
 */
public class Day03 extends AdventOfCodePuzzle {

    private static final char TREE = '#';
    private static final char GROUND = '.';

    private final char[][] map;

    /** Initializes the forest map */
    public Day03() {
        this.map = readInput()
                .filter(Predicate.not(String::isEmpty))
                .map(String::toCharArray)
                .toArray(char[][]::new);
    }

    @Override
    public long solvePartOne() {
        int squares = 0;
        Set<Integer> treesOnRow = new HashSet<>(map[0].length);
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (map[i][j] != TREE) continue;

                for (Integer treeIndex : treesOnRow) {
                    int distance = j - treeIndex;
                    if (i + distance >= map.length) continue;
                    char[] r = map[i + distance];
                    if (r[j] == TREE && r[treeIndex] == TREE) {
                        squares++;
                    }
                }

                treesOnRow.add(j);
            }

            treesOnRow.clear();
        }

        return squares;
    }

    @Override
    public long solvePartTwo() {
        int squares = 0;
        Set<String> seen = new HashSet<>();
        Set<Point> trees = new HashSet<>(map.length * map[0].length);
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (map[i][j] != TREE) continue;

                Point curr = new Point(i, j);
                for (Point tree : trees) {
                    int dx = Math.abs(curr.x - tree.x);
                    int dy = Math.abs(curr.y - tree.y);

                    Point p1 = translate(curr, dx, dy);
                    Point p2 = translate(tree, dx, dy);

                    if (!p1.equals(tree)
                            && !p2.equals(curr)
                            && isTreeOnMap(map, p1)
                            && isTreeOnMap(map, p2)
                    ) {
                        String hash = hash(Set.of(tree, curr, p1, p2));
                        if (!seen.contains(hash)) {
                            squares++;
                            seen.add(hash);

                            System.out.printf("""
                                    P1=%s
                                    P2=%s
                                    P3=%s
                                    P4=%s
                                    """, tree, curr, p1, p2);
                            debug(map, Set.of(tree, curr, p1, p2));
                        }
                    }
                }

                trees.add(curr);
            }
        }

        return squares;
    }

    /**
     * Returns a new point that is the provided point translated by the
     * given x/y offsets. <b>The input point {@code p} is unchanged</b>.
     *
     * @param p the point to translate.
     * @param dx the x offset.
     * @param dy the y offset.
     * @return the translated point.
     */
    private static Point translate(Point p, int dx, int dy) {
        Point pp = new Point(p);
        pp.translate(dx, dy);
        return pp;
    }

    /**
     * Checks if the given point {@code p} is on the provided map and is
     * a tree. This ensures that the (x,y) coordinates of the point are
     * within the bounds of the map.
     *
     * @param map the map to check against.
     * @param p   the point to check.
     * @return {@code true} if the point is on the map and is a tree.
     */
    private static boolean isTreeOnMap(char[][] map, Point p) {
        return p.x >= 0
                && p.x < map.length
                && p.y >= 0
                && p.y < map[p.x].length
                && map[p.x][p.y] == TREE;
    }

    private static String hash(Set<Point> points) {
        return points.stream()
                .sorted(Comparator.comparingDouble(Point::getX).thenComparingDouble(Point::getY))
                .map(p -> p.x + ":" + p.y)
                .collect(Collectors.joining("-"));
    }

    private static void debug(char[][] map, Set<Point> corners) {
        System.out.println("Found Square:");
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                Point p = new Point(i, j);
                char cell = map[i][j];
                String text = (corners.contains(p))
                        ? "\u001B[32m" + cell + "\u001B[0m"
                        : String.valueOf(cell);

                System.out.print(text);
            }
            System.out.print(System.lineSeparator());
        }
    }

    /** Solve this day's puzzles */
    public static void main(String[] args) {
        new Day03().solvePuzzles();
    }
}
