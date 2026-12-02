package ru.timakden.aoc.year2026

import ru.timakden.aoc.util.measure
import ru.timakden.aoc.util.readInput
import ru.timakden.aoc.year2026.Day02.Waypoint.Companion.toWaypoint

/**
 * [Day 2: Fulminating Farmland](https://adventofcode.com/2026/day/2).
 */
object Day02 {
    @JvmStatic
    fun main(args: Array<String>) {
        measure {
            val input = readInput("year2026/Day02").single()
            println("Part One: ${part1(input)}")
            println("Part Two: ${part2(input)}")
        }
    }

    fun part1(input: String): Int {
        var waypoint = Waypoint.RED
        return input.sumOf {
            val nextWaypoint = it.toWaypoint()
            val acc = waypoint.distanceTo(nextWaypoint)
            waypoint = nextWaypoint
            acc
        }
    }

    fun part2(input: String): Int {
        var waypoint = Waypoint.RED
        val instructions = input.toMutableList()
        var distance = 0
        while (instructions.isNotEmpty()) {
            val nextWaypoint = instructions.maxBy { waypoint.distanceTo(it.toWaypoint()) }.also {
                instructions.remove(it)
            }.toWaypoint()
            distance += waypoint.distanceTo(nextWaypoint)
            waypoint = nextWaypoint
        }

        return distance
    }

    private enum class Waypoint(val value: Char) {
        RED('r'),
        ORANGE('o'),
        YELLOW('y'),
        GREEN('g'),
        BLUE('b'),
        VIOLET('v');

        fun distanceTo(other: Waypoint): Int {
            val distance = (other.ordinal - ordinal).mod(entries.size)
            return if (distance == 0) entries.size else distance
        }

        companion object {
            fun Char.toWaypoint(): Waypoint = entries.first { it.value == this }
        }
    }
}
