package ru.timakden.aoc.year2026

import ru.timakden.aoc.util.Point
import ru.timakden.aoc.util.isSquare
import ru.timakden.aoc.util.measure
import ru.timakden.aoc.util.readInput

/**
 * [Day 3: Foggy Forest](https://adventofcode.com/2026/day/3).
 */
object Day03 {
    @JvmStatic
    fun main(args: Array<String>) {
        measure {
            val input = readInput("year2026/Day03")
            println("Part One: ${part1(input)}")
            println("Part Two: ${part2(input)}")
        }
    }

    fun part1(input: List<String>): Int {
        val map = input.map { it.toCharArray() }.toTypedArray()
        val lastIndex = map.lastIndex
        var squares = 0

        for (i in 0..lastIndex) {
            for (j in 0..lastIndex) {
                if (map[i][j] == '#') {
                    var delta = 1
                    while (delta <= lastIndex) {
                        val _ = runCatching {
                            if (map[i + delta][j] == '#' &&
                                map[i][j + delta] == '#' &&
                                map[i + delta][j + delta] == '#'
                            ) {
                                squares++
                            }
                        }
                        delta++
                    }
                }
            }
        }


        return squares
    }

    fun part2(input: List<String>): Int {
        val points = buildSet {
            input.forEachIndexed { i, row -> row.forEachIndexed { j, c -> if (c == '#') add(Point(i, j)) } }
        }

        var squares = 0

        for (p in points) {
            for (q in points) {
                if (p == q) continue

                (val x, val y) = q - p
                val rotatedSide = Point(-y, x)
                val corner1 = p + rotatedSide
                val corner2 = q + rotatedSide

                if (corner1 in points && corner2 in points && listOf(p, q, corner2, corner1).isSquare()) squares++
            }
        }

        return squares / 4
    }
}
