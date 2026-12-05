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
package com.brm.aoc.core;

import java.util.Arrays;

/**
 * Represents a two-dimensional square with four corners.
 *
 * @author Ben Michael
 * @since 0.0.1
 */
public record Square(Point2D p1, Point2D p2, Point2D p3, Point2D p4) {

    /**
     * Returns a new {@link Square} from an unsorted set of four points.
     *
     * @param p1 the first point.
     * @param p2 the second point.
     * @param p3 the third point.
     * @param p4 the fourth point.
     * @return the created square.
     */
    public static Square ofUnsorted(Point2D p1, Point2D p2, Point2D p3, Point2D p4) {
        Point2D[] corners = new Point2D[]{ p1, p2, p3, p4 };
        Arrays.sort(corners);
        return new Square(corners[0], corners[1], corners[2], corners[3]);
    }
}
