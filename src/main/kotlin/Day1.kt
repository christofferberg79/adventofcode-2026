package cberg.aoc2025

class Day1(private val input: Input) {

    fun part1() = input.sortedByOccurrence().takeLast(3).multiply()

    fun part2() = input.sortedByOccurrence().take(3).multiply()

    private fun Input.sortedByOccurrence() = intLines().groupingBy { it }.eachCount().toList()
        .sortedBy { it.second }.map { it.first }

    private fun List<Int>.multiply() = fold(1, Int::times)
}

