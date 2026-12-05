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
package com.brm.aoc.core;

import java.util.Comparator;

/**
 * Two directional point tuple
 *
 * @author benjaminmichael
 * @since 12-7-25
 */
public record Point2D(int x, int y) implements Comparable<Point2D> {

    /**
     * Return a transform of this point, adding the given
     * values for {@code x} and {@code y} to the point's
     * current value.
     *
     * @param x the x transform.
     * @param y the y transform.
     * @return the transformed point.
     */
    public Point2D transform(int x, int y) {
        return new Point2D(x() + x, y() + y);
    }

    /**
     * Checks if this point lies within the bounds of the given map. The
     * {@code x} coordinate of this point is interpreted as the column,
     * and {@code y} is the row. This means that the method returns
     * {@code true} iff {@code map[p.y()][p.x()]} is a valid index.
     *
     * @param map the map to check if the point lies inside.
     * @return {@code true} if the point lies within the map, guaranteeing
     * that {@code map[p.y()][p.x()]} is a valid index.
     */
    public boolean isInside(char[][] map) {
        return y() >= 0
                && y() < map.length
                && x() >= 0
                && x() < map[y()].length;
    }

    /**
     * Checks if the given point inside the map is valid and equal to the
     * expected character.
     *
     * @param map      the map to check.
     * @param expected the expected character.
     * @return {@code true} if this point lies within the map, and the value
     * at this point is the {@code expected} character.
     */
    public boolean isTile(char[][] map, char expected) {
        return isInside(map) && map[y()][x()] == expected;
    }

    @Override
    public int compareTo(Point2D o) {
        return Comparator.comparingInt(Point2D::x)
                .thenComparingInt(Point2D::y)
                .compare(this, o);
    }
}
