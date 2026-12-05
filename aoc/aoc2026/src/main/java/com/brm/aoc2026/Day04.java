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
import it.unimi.dsi.fastutil.ints.Int2CharArrayMap;
import it.unimi.dsi.fastutil.ints.Int2CharMap;

import java.util.Objects;
import java.util.function.Predicate;

/**
 * Day 4: Perilous Pier
 *
 * @author Ben Michael
 * @since 0.0.1
 */
public class Day04 extends AdventOfCodePuzzle {

    @Override
    public long solvePartOne() {
        return readInput()
                .filter(Objects::nonNull)
                .filter(Predicate.not(String::isBlank))
                .mapToInt(Day04::fewestInstructionsToPrint)
                .sum();
    }

    /**
     * Returns the fewest number of instructions that are required to
     * print the given barcode.
     *
     * <p>For this puzzle, the input is a barcode consisting of characters
     * such as {@code roygbv} or {@code ?}. The goal is to find the shortest
     * repeating string sequence that could be used to print the barcode.
     * In this case, a {@code ?} can be thought of as a wildcard.</p>
     *
     * @param barcode the barcode to print.
     * @return the number of instructions required to print it.
     */
    private static int fewestInstructionsToPrint(String barcode) {
        int inLen = 1;
        int len = barcode.length();

        while (inLen < len) {
            int start = inLen;
            Int2CharMap wildcardMap = new Int2CharArrayMap();

            printingLoop: {
                while (start < len) {
                    for (int b = start, i = 0; b < len && i < inLen; b++, i++) {
                        char bChar = barcode.charAt(b);
                        char iChar = barcode.charAt(i);
                        if (bChar == iChar) {
                            continue;
                        }

                        if (iChar == '?' || bChar == '?') {
                            char val = (iChar == '?') ? bChar : iChar;
                            if (wildcardMap.containsKey(i)) {
                                char existing = wildcardMap.get(i);
                                if (existing != val) {
                                    break printingLoop;
                                }
                            } else {
                                wildcardMap.put(i, val);
                            }
                        } else {
                            break printingLoop;
                        }
                    }

                    start += inLen;
                }

                return inLen;
            }

            inLen++;
        }

        return len;
    }

    @Override
    public long solvePartTwo() {
        String barcode = readInputAsString();
        return fewestInstructionsToPrint(barcode);
    }

    /** Solves day four */
    public static void main(String[] args) {
        new Day04().solvePuzzles();
    }
}
