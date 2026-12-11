package cberg.aoc2026

class Day11(private val input: Input) {

    fun part1() = input.lines().fold(2026L) { acc, line ->
        val parts = line.split(" ")
        val condition = parts.size < 9 ||
                parts[7] == "<" && acc < parts[8].toLong() ||
                parts[7] == ">" && acc > parts[8].toLong()
        if (!condition) {
            acc
        } else if (parts[3] == "+") {
            acc + parts[4].toLong()
        } else {
            parts[2].toLong() - acc
        }
    }

    fun part2() = 0
}
