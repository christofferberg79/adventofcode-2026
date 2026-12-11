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

    fun part2() = input.lines().reversed().fold(setOf(2026L)) { accs, line ->
        buildSet {
            val parts = line.split(" ")
            for (acc in accs) {
                val maybe = if (parts[3] == "+") {
                    acc - parts[4].toLong()
                } else {
                    parts[2].toLong() - acc
                }
                if (parts.size >= 9) {
                    if (parts[7] == "<" && acc >= parts[8].toLong() ||
                        parts[7] == ">" && acc <= parts[8].toLong()
                    ) {
                        add(acc)
                    }
                    if (parts[7] == "<" && maybe < parts[8].toLong() ||
                        parts[7] == ">" && maybe > parts[8].toLong()
                    ) {
                        add(maybe)
                    }
                } else {
                    add(maybe)
                }
            }
        }
    }.size
}
