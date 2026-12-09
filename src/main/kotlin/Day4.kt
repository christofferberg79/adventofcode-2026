package cberg.aoc2026

class Day4(private val input: Input) {

    fun part1() = input.lines().sumOf { line -> minInstructions(line) }

    private fun minInstructions(barcode: String) = (1..barcode.length).first { length ->
        repeats(barcode.toCharArray(), length)
    }

    private fun repeats(barcode: CharArray, length: Int): Boolean {
        for (i in barcode.indices) {
            val j = i % length
            if (barcode[j] == '?')
                barcode[j] = barcode[i]
            if (barcode[i] != '?' && barcode[i] != barcode[j])
                return false
        }
        return true
    }

    fun part2() = minInstructions(input.lines().joinToString(""))
}

