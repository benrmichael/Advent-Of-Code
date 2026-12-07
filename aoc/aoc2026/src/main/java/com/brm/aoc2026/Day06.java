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
import it.unimi.dsi.fastutil.longs.Long2ObjectArrayMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.LongArraySet;
import it.unimi.dsi.fastutil.longs.LongIntPair;
import it.unimi.dsi.fastutil.longs.LongSet;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Day 6: Obscured Airfield
 *
 * @author Ben Michael
 * @since 0.0.1
 */
public class Day06 extends AdventOfCodePuzzle {


    private Long2ObjectMap<LongSet> readLightGrid() {
        Long2ObjectMap<LongSet> lights = new Long2ObjectArrayMap<>();

        super.readInput()
                .filter(Objects::nonNull)
                .filter(Predicate.not(String::isBlank))
                .forEach(str -> {
                    String[] split = str.split("-");
                    long id = Long.parseLong(split[0]);
                    LongSet connections = lights.computeIfAbsent(id, _ -> new LongArraySet());
                    String[] connectedLights = split[1].split(",");
                    for (String connection : connectedLights) {
                        long connectedLightId = Long.parseLong(connection);
                        LongSet connectedLightConnections = lights.computeIfAbsent(connectedLightId, _ -> new LongArraySet());
                        connectedLightConnections.add(id);
                        connections.add(connectedLightId);
                    }
                });

        return lights;
    }

    @Override
    public long solvePartOne() {
        // I call this algorithm: "Peeling the onion"!
        Long2ObjectMap<LongSet> lights = readLightGrid();
        LongSet remaining = new LongArraySet(lights.keySet());
        while (remaining.size() > 1) {
            LongSet edges = lights.long2ObjectEntrySet().stream()
                    .filter(e -> e.getValue().size() < 4)
                    .map(Long2ObjectMap.Entry::getLongKey)
                    .collect(Collectors.toCollection(LongArraySet::new));

            remaining.removeAll(edges);
            for (long light : edges) {
                LongSet c = lights.remove(light);
                for (long cId : c) {
                    lights.get(cId).remove(light);
                }
            }
        }

        return (remaining.size() == 1)
                ? remaining.iterator().nextLong()
                : -1L;
    }

    /** Anchor point used to find 2026 */
    record AnchorPoint(long id, int distance, int x, int y) { }

    @Override
    public long solvePartTwo() {
        Long2ObjectMap<LongSet> lights = readLightGrid();

        long target = 2026;
        int fromL1 = distance(1L, target, lights);
        int fromL2 = distance(2L, target, lights);
        int fromL3 = distance(3L, target, lights);

        List<AnchorPoint> anchors = List.of(
                new AnchorPoint(1, fromL1, 47, 30),
                new AnchorPoint(2, fromL2, 29, 59),
                new AnchorPoint(3, fromL3, 56, 35));

        AnchorPoint closest = anchors.stream()
                .min(Comparator.comparingInt(AnchorPoint::distance))
                .orElseThrow();

        // Just using the closest point and walking along every single
        // point it could form and checking if it satisfies all the other
        // anchors... this gives me more than one answer, which I had to
        // try one-by-one. There has to be a better way to solve this so
        // revisit if we get time!
        int d = closest.distance();
        for (int dx = -d; dx <= d; dx++) {
            int dy = d - Math.abs(dx);
            for (int sign : new int[]{1, -1}) {
                int x = closest.x() + dx;
                int y = closest.y() + (dy * sign);

                if (matchesAll(x, y, anchors)) {
                    System.out.printf("(%d,%d)%n", x, y);
                }
            }
        }

        // No real return value here
        return -1L;
    }

    /**
     * Checks if the distance from each anchor to the target light is
     * equal to the distance from the anchor to the given (x,y).
     *
     * @param x the candidate point x coordinate.
     * @param y the candidate point y coordinate.
     * @param anchors the anchor points.
     * @return {@code true} if the given point (x,y) is the expected
     * distance away from each anchor.
     */
    private static boolean matchesAll(int x, int y, Collection<AnchorPoint> anchors) {
        for (AnchorPoint a : anchors) {
            int d = Math.abs(x - a.x()) + Math.abs(y - a.y());
            if (d != a.distance()) {
                return false;
            }
        }

        return true;
    }

    /** Returns the shortest distance between {@code from} and {@code to}
     * in the light grid, or {@link Integer#MAX_VALUE} if the light is
     * unreachable. */
    private int distance(long from, long to, Long2ObjectMap<LongSet> lights) {
        LongSet seen = new LongArraySet();
        seen.add(from);

        Queue<LongIntPair> queue = new ArrayDeque<>();
        queue.add(LongIntPair.of(from, 0));
        while (!queue.isEmpty()) {
            LongIntPair top = queue.poll();

            long curr = top.leftLong();
            int distance = top.rightInt();
            if (curr == to) {
                return distance;
            }

            for (long c : lights.get(curr)) {
                if (!seen.contains(c)) {
                    seen.add(c);
                    queue.offer(LongIntPair.of(c, distance + 1));
                }
            }
        }

        return Integer.MAX_VALUE;
    }

    /** Solves today's puzzles */
    static void main() {
        new Day06().solvePuzzles();
    }
}
