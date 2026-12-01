package ru.timakden.aoc

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import ru.timakden.aoc.year2026.Day01

class AdventOfCode2026Spec : FunSpec({
    context("Year 2026") {
        context("Day 1: Dusty Shed") {
            val input = listOf(
                "57",
                "57",
                "55",
                "57",
                "76",
                "78",
                "57",
                "45",
                "43",
                "78",
                "43",
                "76",
                "43",
                "78",
                "57",
                "45",
                "57",
                "76",
                "43",
                "43",
                "76"
            )
            test("Part One") {
                val expected = 186276
                Day01.part1(input) shouldBe expected
            }
            test("Part Two") {
                val expected = 193050
                Day01.part2(input) shouldBe expected
            }
        }
    }
})
