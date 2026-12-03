package ru.timakden.aoc.util

import kotlin.math.abs

/**
 * Represents a point in a two-dimensional space.
 *
 * @property x The x-coordinate of the point.
 * @property y The y-coordinate of the point.
 *
 * @constructor Creates a Point instance.
 */
data class Point(val x: Int = 0, val y: Int = 0) {
    /**
     * Adds the coordinates of the given point to this point, creating a new Point instance with the updated coordinates.
     *
     * @param other The point to be added.
     * @return A new Point instance with the updated coordinates.
     */
    operator fun plus(other: Point) = Point(x + other.x, y + other.y)

    /**
     * Subtracts the coordinates of the given point from this point, creating a new Point instance with the updated coordinates.
     *
     * @param other The point to be subtracted.
     * @return A new Point instance with the updated coordinates.
     */
    operator fun minus(other: Point) = Point(x - other.x, y - other.y)

    /**
     * Moves the current point downwards by subtracting the steps from the y-coordinate.
     *
     * @param steps The number of steps to move down. Default value is 1.
     * @return A new Point instance with updated coordinates.
     */
    fun moveDown(steps: Int = 1) = this + Point(0, -steps)

    /**
     * Moves the current point to the left by subtracting the given number of steps from the x-coordinate.
     *
     * @param steps The number of steps to move to the left. Default value is 1.
     * @return A new Point instance with updated coordinates.
     */
    fun moveLeft(steps: Int = 1) = this + Point(-steps, 0)

    /**
     * Moves the current point to the right by adding the given number of steps to the x-coordinate.
     *
     * @param steps The number of steps to move to the right. Default value is 1.
     * @return A new Point instance with updated coordinates.
     */
    fun moveRight(steps: Int = 1) = this + Point(steps, 0)

    /**
     * Moves the current point upwards by adding the steps to the y-coordinates.
     *
     * @param steps The number of steps to move up. Default value is 1.
     * @return A new Point instance with updated coordinates.
     */
    fun moveUp(steps: Int = 1) = this + Point(0, steps)

    /**
     * Moves the current point diagonally up and to the left by subtracting the specified number of steps
     * from the x-coordinate and adding it to the y-coordinate, resulting in a new Point instance with updated coordinates.
     *
     * @param steps The number of steps to move diagonally up and left. Default value is 1.
     * @return A new Point instance with updated coordinates.
     */
    fun moveUpLeft(steps: Int = 1) = this + Point(-steps, steps)

    /**
     * Moves the current point diagonally up and to the right by adding the specified number of steps
     * to both the x-coordinate and the y-coordinate, resulting in a new Point instance with updated coordinates.
     *
     * @param steps The number of steps to move diagonally up and right. Default value is 1.
     * @return A new Point instance with updated coordinates.
     */
    fun moveUpRight(steps: Int = 1) = this + Point(steps, steps)

    /**
     * Moves the current point diagonally down and to the left by subtracting the specified number of steps
     * from both the x-coordinate and the y-coordinate, resulting in a new Point instance with updated coordinates.
     *
     * @param steps The number of steps to move diagonally down and left. Default value is 1.
     * @return A new Point instance with updated coordinates.
     */
    fun moveDownLeft(steps: Int = 1) = this + Point(-steps, -steps)

    /**
     * Moves the current point diagonally down and to the right by adding the specified number of steps
     * to the x-coordinate and subtracting it from the y-coordinate, resulting in a new Point instance with updated coordinates.
     *
     * @param steps The number of steps to move diagonally down and right. Default value is 1.
     * @return A new Point instance with updated coordinates.
     */
    fun moveDownRight(steps: Int = 1) = this + Point(steps, -steps)

    /**
     * Checks if a point is inside a polygon. Sources:
     *
     * * [Habr](https://habr.com/ru/articles/125356/)
     * * [Wikipedia](https://en.wikipedia.org/wiki/Point_in_polygon)
     *
     * @param polygon The polygon to check against.
     * @return true if the point is inside the polygon, false otherwise.
     */
    fun isInPolygon(polygon: Polygon): Boolean {
        val qPatt = arrayOf(intArrayOf(0, 1), intArrayOf(3, 2))

        if (polygon.size < 3) return false

        var predPoint = Pair(polygon.vertices.last().x - x, polygon.vertices.last().y - y)
        var predQ = qPatt[if (predPoint.second < 0) 1 else 0][if (predPoint.first < 0) 1 else 0]
        var w = 0

        for (point in polygon.vertices) {
            val curPoint = Pair(point.x - x, point.y - y)
            val q = qPatt[if (curPoint.second < 0) 1 else 0][if (curPoint.first < 0) 1 else 0]

            when (q - predQ) {
                -3 -> ++w
                3 -> --w
                -2 -> if (predPoint.first * curPoint.second >= predPoint.second * curPoint.first) ++w
                2 -> if (predPoint.first * curPoint.second < predPoint.second * curPoint.first) --w
            }

            predPoint = curPoint
            predQ = q
        }

        return w != 0
    }

    /**
     * Calculates the Manhattan distance between this point and the given point.
     *
     * The Manhattan distance is defined as the sum of the absolute differences between the
     * x-coordinates and the y-coordinates of two points.
     *
     * @param other The other point to calculate the distance to.
     * @return The Manhattan distance between this point and the other point.
     */
    fun distanceTo(other: Point) = abs(x - other.x) + abs(y - other.y)

    /**
     * Computes and returns a list of all neighboring points surrounding the current point.
     *
     * The neighbors include:
     * - Directly adjacent points: down, left, right, up.
     * - Diagonal points: down-left, down-right, up-left, up-right.
     *
     * @return A list of points representing the neighbors of the current point.
     */
    fun neighbors() = listOf(
        this + DOWN,
        this + LEFT,
        this + RIGHT,
        this + UP,
        this + DOWN_LEFT,
        this + DOWN_RIGHT,
        this + UP_LEFT,
        this + UP_RIGHT
    )

    override fun toString() = "($x, $y)"

    companion object {
        val DOWN = Point(0, -1)
        val LEFT = Point(-1, 0)
        val RIGHT = Point(1, 0)
        val UP = Point(0, 1)
        val DOWN_LEFT = Point(-1, -1)
        val DOWN_RIGHT = Point(1, -1)
        val UP_LEFT = Point(-1, 1)
        val UP_RIGHT = Point(1, 1)
    }
}

/**
 * Checks whether the points in this list are the vertices of a square, in any order and regardless of rotation.
 *
 * Works by examining the six pairwise squared distances: a square has four equal sides and two equal
 * diagonals, with each diagonal being twice the side (in squared terms). A rhombus fails the
 * equal-diagonals check, a non-square rectangle fails the equal-sides check.
 *
 * @return true if the points form a square, false otherwise.
 */
fun List<Point>.isSquare(): Boolean {
    if (size != 4 || toSet().size != 4) return false

    fun distanceSq(p: Point, q: Point) = (p.x - q.x) * (p.x - q.x) + (p.y - q.y) * (p.y - q.y)

    val distances = indices.flatMap { i -> (i + 1 until 4).map { j -> distanceSq(this[i], this[j]) } }.sorted()
    val side = distances.first()
    return side > 0 && distances.take(4).all { it == side } && distances[4] == distances[5] && distances[4] == 2 * side
}
