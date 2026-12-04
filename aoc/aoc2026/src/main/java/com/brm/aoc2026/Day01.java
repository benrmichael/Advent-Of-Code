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

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/**
 * Day 1: Dusty Shed
 *
 * @author benjaminmichael
 * @since 12-3-26
 */
public class Day01 extends AdventOfCodePuzzle {

    private final Map<Long, Integer> counts = new HashMap<>();

    /**
     * Constructs the initial day, and accumulates the puzzle input for
     * the first pass.
     */
    public Day01() {
        readInput(Long::parseLong).forEach(id ->
                counts.merge(id, 1, Integer::sum));
    }

    @Override
    public long solvePartOne() {
        return product(Map.Entry.<Long, Integer>comparingByValue().reversed());
    }

    @Override
    public long solvePartTwo() {
        return product(Map.Entry.comparingByValue());
    }

    /**
     * Calculates the product of the top 3 items in the count map using the
     * given comparator to order them.
     *
     * @param order how to order the things.
     * @return the product of the first three items after sorting.
     */
    private long product(Comparator<Map.Entry<Long, Integer>> order) {
        return counts.entrySet().stream()
                .sorted(order.thenComparing(Map.Entry.comparingByKey()))
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }

    /** Solve day one */
    public static void main(String[] args) {
        new Day01().solvePuzzles();
    }
}