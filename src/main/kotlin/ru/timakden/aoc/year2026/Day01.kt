package ru.timakden.aoc.year2026

import ru.timakden.aoc.util.measure
import ru.timakden.aoc.util.readInput

/**
 * [Day 1: Dusty Shed](https://adventofcode.com/2026/day/1).
 */
object Day01 {
    @JvmStatic
    fun main(args: Array<String>) {
        measure {
            val input = readInput("year2026/Day01")
            println("Part One: ${part1(input)}")
            println("Part Two: ${part2(input)}")
        }
    }

    fun part1(input: List<String>) = productOfTop3(input, compareByDescending { it.value })

    fun part2(input: List<String>) = productOfTop3(input, compareBy { it.value })

    private fun productOfTop3(
        input: List<String>,
        comparator: Comparator<Map.Entry<Int, Int>>,
    ) = input.map { it.toInt() }
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedWith(comparator)
        .take(3)
        .fold(1) { acc, entry -> acc * entry.key }
}
