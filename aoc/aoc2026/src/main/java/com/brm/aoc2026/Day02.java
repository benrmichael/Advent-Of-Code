/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package com.brm.aoc2026;

import com.brm.aoc.core.AdventOfCodePuzzle;

/**
 * Day 1: Fulminating Farmland
 *
 * @author benjaminmichael
 * @since 12-3-26
 */
public class Day02 extends AdventOfCodePuzzle {

    private final String instructions;
    private static final String WAYPOINTS = "roygbv";

    public Day02() {
        instructions = readInputAsString();
    }

    @Override
    public long solvePartOne() {
        int travelled = 0;
        int current = 'r';

        for (char c : instructions.toCharArray()) {
            int d = distance(current, c);
            travelled += d;
            current = c;
        }

        return travelled;
    }

    @Override
    public long solvePartTwo() {
        long n = instructions.length();
        int minIdx = Integer.MAX_VALUE;
        for (char c : instructions.toCharArray()) {
            if (c == 'r') continue;
            minIdx = Math.min(minIdx, WAYPOINTS.indexOf(c));
        }

        // If every instruction is an 'r', then we move a full lap every
        // time. Otherwise, we lose at most one full lap, but gain back the
        // distance travelled to the closest waypoint.
        return (minIdx == Integer.MAX_VALUE)
                ? 6 * n
                : 6 * (n - 1) + minIdx;
    }

    /**
     * Calculates the distance between the two waypoints.
     *
     * @param from the first waypoint.
     * @param to the second waypoint.
     * @return the distance between the two.
     */
    private int distance(int from, int to) {
        int a = WAYPOINTS.indexOf(from);
        int b = WAYPOINTS.indexOf(to);
        return Math.floorMod(b - a - 1, WAYPOINTS.length()) + 1;
    }

    /** Solve day one */
    public static void main(String[] args) {
        new Day02().solvePuzzles();
    }
}