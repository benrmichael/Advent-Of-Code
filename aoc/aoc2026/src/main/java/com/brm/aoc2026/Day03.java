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
import com.brm.aoc.core.Square;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

/**
 * Day 3: Foggy Forest
 *
 * @author Ben Michael
 * @since 0.0.1
 */
public class Day03 extends AdventOfCodePuzzle {

    private static final char TREE = '#';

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
        for (int r = 0; r < map.length; r++) {
            treesOnRow.clear();
            for (int c = 0; c < map[r].length; c++) {
                if (map[r][c] != TREE) {
                    continue;
                }

                for (Integer treeCol : treesOnRow) {
                    int side = c - treeCol;
                    int bottomRow = r + side;
                    if (bottomRow >= map.length) {
                        continue;
                    }

                    if (map[bottomRow][c] == TREE && map[bottomRow][treeCol] == TREE) {
                        squares++;
                    }
                }

                treesOnRow.add(c);
            }
        }

        return squares;
    }

    @Override
    public long solvePartTwo() {
        List<Point2D> trees = new ArrayList<>();
        for (int r = 0; r < map.length; r++) {
            for (int c = 0; c < map[r].length; c++) {
                Point2D p = new Point2D(r, c);
                if (p.isTile(map, TREE)) {
                    trees.add(p);
                }
            }
        }

        long squares = 0L;
        Set<Square> seen = new HashSet<>();
        for (int i = 0; i < trees.size(); i++) {
            Point2D a = trees.get(i);
            for (int j = i + 1; j < trees.size(); j++) {
                Point2D b = trees.get(j);
                int dx = b.x() - a.x();
                int dy = b.y() - a.y();

                squares += checkSquareFromPerpendicular(a, b, -dy, dx, seen);
                squares += checkSquareFromPerpendicular(a, b, dy, -dx, seen);
            }
        }

        return squares;
    }

    /**
     * Checks if a square formed perpendicular from the given rotation
     * points {@code a} and {@code b} creates a valid square.
     *
     * @param a the first point.
     * @param b the second point.
     * @param px the x offset.
     * @param py the y offset.
     * @param seen the squares seen so far.
     * @return {@code 1} if a new square was formed, or {@code 0} if no
     * square could be formed, or it already existed.
     */
    private int checkSquareFromPerpendicular(Point2D a, Point2D b, int px, int py, Set<Square> seen) {
        Point2D c = b.transform(px, py);
        Point2D d = a.transform(px, py);

        if (!c.isTile(map, TREE) || !d.isTile(map, TREE)) {
            return 0;
        }

        Square square = Square.ofUnsorted(a, b, c, d);
        return seen.add(square) ? 1 : 0;
    }

    /** Solve this day's puzzles */
    public static void main(String[] args) {
        new Day03().solvePuzzles();
    }
}
