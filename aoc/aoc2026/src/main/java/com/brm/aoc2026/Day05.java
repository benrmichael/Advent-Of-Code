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
import jakarta.annotation.Nonnull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

/**
 * Day 5: Rhythmic Factory
 *
 * @author Ben Michael
 * @since 0.0.1
 */
public class Day05 extends AdventOfCodePuzzle {

    /**
     * The fancy microwave buttons that are available to be pressed,
     * this is the puzzle input.
     */
    private final List<MicrowaveButton> buttons;

    public Day05() {
        this.buttons = readInput("\\s+")
                .flatMap(Arrays::stream)
                .filter(Predicate.not(String::isBlank))
                .map(MicrowaveButton::parse)
                .toList();
    }

    @Override
    public long solvePartOne() {
        Set<Long> numbers = new HashSet<>();
        numbers.add(0L);
        pressNextButton(0L, numbers, new ArrayList<>(3));

        return numbers.stream()
                .mapToLong(Long::longValue)
                .sum();
    }

    /**
     * Presses each button in {@link #buttons}, giving it an input of the
     * current {@code value}, then proceeds to click each button again
     * for every unique input. Capped at three button presses.
     *
     * @param value   the current microwave value.
     * @param out     the result output set.
     * @param pressed the buttons pressed so far.
     */
    private void pressNextButton(long value, Set<Long> out, List<MicrowaveButton> pressed) {
        if (pressed.size() >= 3) {
            return;
        }

        for (MicrowaveButton button : buttons) {
            long v = button.apply(value);
            pressed.add(button);
            System.out.printf("Value = %d, Pressed = %s%n", value, pressed);
            out.add(v);
            pressNextButton(v, out, pressed);
            pressed.removeLast();
        }
    }

    @Override
    public long solvePartTwo() {
        Set<Long> numbers = new HashSet<>();
        numbers.add(0L);
        pressNextButton2(0L, numbers, new ArrayList<>(3));

        return numbers.stream()
                .mapToLong(Long::longValue)
                .sum();
    }

    /**
     * Presses each button in {@link #buttons}, giving it an input of the
     * current {@code value}, then proceeds to click each button again
     * for every unique input. Capped at three button presses.
     *
     * @param value   the current microwave value.
     * @param out     the result output set.
     * @param pressed the buttons pressed so far.
     */
    private void pressNextButton2(long value, Set<Long> out, List<MicrowaveButton> pressed) {
        for (MicrowaveButton button : buttons) {
            long v = button.apply(value);
            if (v >= 10_000 || v == 0 || out.contains(v)) {
                continue;
            }

            pressed.add(button);
            out.add(v);
            pressNextButton2(v, out, pressed);
            pressed.removeLast();
        }
    }

    /** Solve day five's puzzles */
    static void main() {
        new Day05().solvePuzzles();
    }

    //---- interface MicrowaveButton -------------------------------------

    /** Fancy microwave button that can be pressed */
    sealed interface MicrowaveButton {

        /**
         * Press this button and apply its action to the current value
         * displayed on the microwave screen.
         *
         * @param value the current value on the microwave.
         * @return the value after this button has been pressed.
         */
        long apply(long value);

        /**
         * Parses the given input into a microwave button. If the input is
         * not a valid microwave button an exception is thrown.
         *
         * @param input the input to parse (from puzzle input).
         * @return the parsed microwave button.
         */
        static MicrowaveButton parse(String input) {
            input = input.substring(1, input.length() - 1);
            return switch (input) {
                case "oct" -> OctalButton.INSTANCE;
                case "bksp" -> BackspaceButton.INSTANCE;
                default -> {
                    char c1 = input.charAt(0);
                    String r = (input.length() > 1) ? input.substring(1) : input;
                    if (c1 == '*') yield new MultiplyButton(Long.parseLong(r));
                    else if (c1 == '/') yield new DivideButton(Long.parseLong(r));
                    else if (r.startsWith("->")) yield new ReplacementButton(c1, r.charAt(2));
                    else yield new AppendButton(Long.parseLong(r));
                }
            };
        }

        /**
         * When pressed, replaces all instances of {@code from} in the
         * display value with {@code to}.
         *
         * @param from the number to replace.
         * @param to   the number to replace with.
         */
        record ReplacementButton(char from, char to) implements MicrowaveButton {
            @Override
            public long apply(long value) {
                String s = Long.toString(value);
                return Long.parseLong(s.replace(from, to));
            }

            @Nonnull
            @Override
            public String toString() {
                return "[" + from() + "->" + to() + "]";
            }
        }

        /**
         * Appends the given number to the microwave display value. If
         * the number is {@code 0}, this number merely replaces the value.
         * Otherwise, it is appended (i.e., {@code 9} appended with a value
         * of {@code 3} would be {@code 93}).
         *
         * @param number the number to append.
         */
        record AppendButton(long number) implements MicrowaveButton {
            @Override
            public long apply(long value) {
                return (value == 0)
                        ? number()
                        : (value * 10) + number();
            }

            @Nonnull
            @Override
            public String toString() {
                return "[" + number() + "]";
            }
        }

        /**
         * Divides the current microwave value by the contained divisor.
         * The returned value is <b>rounded down</b>.
         */
        record DivideButton(long divisor) implements MicrowaveButton {
            @Override
            public long apply(long value) {
                if (divisor() == 0) {
                    return 0;
                }

                return Math.floorDiv(value, divisor());
            }

            @Nonnull
            @Override
            public String toString() {
                return "[/" + divisor() + "]";
            }
        }

        /** Multiplies the current value by some factor */
        record MultiplyButton(long factor) implements MicrowaveButton {
            @Override
            public long apply(long value) {
                return factor() * value;
            }

            @Nonnull
            @Override
            public String toString() {
                return "[*" + factor() + "]";
            }
        }

        /**
         * Converts the value displayed on the microwave into its octal
         * form.
         */
        final class OctalButton implements MicrowaveButton {

            static final OctalButton INSTANCE = new OctalButton();

            @Override
            public long apply(long value) {
                if (value == 0) {
                    return 0;
                }

                int i = 0;
                long[] octal = new long[64];
                while (value > 0) {
                    octal[i++] = value % 8;
                    value /= 8;
                }

                long result = 0;
                for (int j = i - 1; j >= 0; j--) {
                    result = (result * 10) + octal[j];
                }

                return result;
            }

            @Nonnull
            @Override
            public String toString() {
                return "[oct]";
            }
        }

        /**
         * Removes the rightmost digit of the displayed value. If the
         * displayed value only has one digit, the value becomes zero
         * again.
         */
        final class BackspaceButton implements MicrowaveButton {

            static final BackspaceButton INSTANCE = new BackspaceButton();

            @Override
            public long apply(long value) {
                return (value != 0)
                        ? Math.floorDiv(value, 10)
                        : 0;
            }

            @Nonnull
            @Override
            public String toString() {
                return "[bksp]";
            }
        }
    }
}
