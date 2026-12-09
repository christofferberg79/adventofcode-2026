package cberg.aoc2026

class Day2(private val input: String) {

    fun part1() = input.map { "roygbv".indexOf(it) }.fold(0) { pos, to -> pos + steps(pos, to) }

    private fun steps(from: Int, to: Int) = (to - from % 6 + 6 - 1) % 6 + 1

    fun part2() = input.map { "roygbv".indexOf(it) }.map { (it - 1).mod(6) + 1 }
        .groupingBy { it }.eachCount()
        .toList().sortedByDescending { it.first }
        .fold(0) { pos, (color, count) -> pos + steps(pos, color) + (count - 1) * 6 }
}
