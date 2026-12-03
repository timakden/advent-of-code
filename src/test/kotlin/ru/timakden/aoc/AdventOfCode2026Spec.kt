package ru.timakden.aoc

import io.kotest.core.spec.style.FunSpec
import io.kotest.core.tuple
import io.kotest.datatest.withData
import io.kotest.matchers.shouldBe
import ru.timakden.aoc.year2026.Day01
import ru.timakden.aoc.year2026.Day02
import ru.timakden.aoc.year2026.Day03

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

        context("Day 2: Fulminating Farmland") {
            context("Part Two") {
                withData(
                    nameFn = { "input = ${it.a}, expected = ${it.b}" },
                    ts = listOf(
                        tuple("roygbv", 11),
                        tuple("vbgyor", 30),
                        tuple("vvvvvv", 35)
                    )
                ) { (input, expected) ->
                    Day02.part1(input) shouldBe expected
                }
            }
            context("Part Two") {
                withData(
                    nameFn = { "input = ${it.a}, expected = ${it.b}" },
                    ts = listOf(
                        tuple("rybryb", 32),
                        tuple("vrvbvg", 33),
                        tuple("groovyyoyo", 55),
                        tuple("roygbvroygbvroygbv", 103)
                    )
                ) { (input, expected) ->
                    Day02.part2(input) shouldBe expected
                }
            }
        }

        context("Day 3: Foggy Forest") {
            context("Part One") {
                withData(
                    nameFn = { "input = ${it.a}, expected = ${it.b}" },
                    ts = listOf(
                        tuple(
                            listOf(
                                "#...#",
                                ".....",
                                ".....",
                                ".....",
                                "#...#"
                            ),
                            1
                        ),
                        tuple(
                            listOf(
                                ".#..#",
                                ".....",
                                ".....",
                                ".#..#",
                                "....."
                            ),
                            1
                        ),
                        tuple(
                            listOf(
                                ".....",
                                ".....",
                                ".##..",
                                ".##..",
                                "....."
                            ),
                            1
                        ),
                        tuple(
                            listOf(
                                "#.###",
                                ".##.#",
                                "##.##",
                                ".#.#.",
                                ".##.#"
                            ),
                            1
                        ),
                        tuple(
                            listOf(
                                "#..#",
                                ".##.",
                                ".##.",
                                "#..#"
                            ),
                            2
                        ),
                        tuple(
                            listOf(
                                "#...#",
                                ".....",
                                "..#.#",
                                ".....",
                                "#.#.#"
                            ),
                            2
                        ),
                        tuple(
                            listOf(
                                "#...#..",
                                ".......",
                                "..#...#",
                                ".......",
                                "#...#..",
                                ".......",
                                "..#...#"
                            ),
                            2
                        ),
                        tuple(
                            listOf(
                                ".##..",
                                ".##.#",
                                ".....",
                                "#.##.",
                                "..##."
                            ),
                            2
                        ),
                        tuple(
                            listOf(
                                "#.#.#",
                                ".....",
                                "#.#.#",
                                ".....",
                                "#.#.#"
                            ),
                            5
                        ),
                        tuple(
                            listOf(
                                "#####",
                                "#####",
                                "#####",
                                "#####",
                                "#####"
                            ),
                            30
                        )
                    )
                ) { (input, expected) ->
                    Day03.part1(input) shouldBe expected
                }
            }

            context("Part Two") {
                withData(
                    nameFn = { "input = ${it.a}, expected = ${it.b}" },
                    ts = listOf(
                        tuple(
                            listOf(
                                "#...#",
                                ".....",
                                ".....",
                                ".....",
                                "#...#"
                            ),
                            1
                        ),
                        tuple(
                            listOf(
                                ".#...",
                                "....#",
                                ".....",
                                "#....",
                                "...#."
                            ),
                            1
                        ),
                        tuple(
                            listOf(
                                "..#..",
                                ".....",
                                "#...#",
                                ".....",
                                "..#.."
                            ),
                            1
                        ),
                        tuple(
                            listOf(
                                "....#..",
                                ".......",
                                "#......",
                                ".......",
                                "......#",
                                ".......",
                                "..#...."
                            ),
                            1
                        ),
                        tuple(
                            listOf(
                                "#..#..#",
                                ".......",
                                ".......",
                                "#..#..#",
                                ".......",
                                ".......",
                                "#..#..#"
                            ),
                            6
                        ),
                        tuple(
                            listOf(
                                "..#....",
                                "....#..",
                                ".#....#",
                                "...#...",
                                "#....#.",
                                "..#....",
                                "....#.."
                            ),
                            6
                        ),
                        tuple(
                            listOf(
                                "#.###",
                                ".##.#",
                                "##.##",
                                ".#.#.",
                                ".##.#"
                            ),
                            5
                        ),
                        tuple(
                            listOf(
                                "#######",
                                "#######",
                                "#######",
                                "#######",
                                "#######",
                                "#######",
                                "#######"
                            ),
                            196
                        )
                    )
                ) { (input, expected) ->
                    Day03.part2(input) shouldBe expected
                }
            }
        }
    }
})
