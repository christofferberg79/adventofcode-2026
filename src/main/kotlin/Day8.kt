package cberg.aoc2026

class Day8(input: Input) {

    private val seed: String
    private val start: Int
    private val length: Int

    init {
        input.lines().map { it.substringAfterLast(" ") }.let {
            seed = it[0]
            start = it[1].toInt() - 1
            length = it[2].toInt()
        }
    }

    fun part1(): String {
        val chars = seed.toMutableList()
        var n = 0
        while (chars.size < start + length) {
            chars += chars.subList(n, 2 * n + 1).reversed()
            n++
        }
        return chars.subList(start, start + length).joinToString("")
    }

    fun part2(): String {
        val start = start + 100000000000000
        return (start..<start + length).map { pos -> letterAt(pos) }.joinToString("")
    }

    fun letterAt(position: Long): Char {
        var position = position
        while (position >= seed.length) {
            position = sourceOf(position)
        }
        return seed[position.toInt()]
    }

    private fun sourceOf(position: Long): Long {
        var start = seed.length.toLong()
        var size = 1L
        while (start + size <= position) {
            start += size++
        }
        return 2 * (size - 1) - (position - start)
    }
}
