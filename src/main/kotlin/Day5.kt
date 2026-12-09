package cberg.aoc2026

class Day5(input: Input) {

    fun interface Button {
        fun push(input: Int): Int
    }

    private val buttons = input.oneLine().split(" ").map { it.drop(1).dropLast(1) }.map { button ->
        when {
            button == "bksp" -> Button { it / 10 }
            button == "oct" -> Button { it.toString(8).toInt() }
            button.contains("->") -> button.split("->").let { (a, b) -> Button { it.toString().replace(a, b).toInt() } }
            button.startsWith("/") -> button.drop(1).toInt().let { a -> Button { it / a } }
            button.startsWith("*") -> button.drop(1).toInt().let { a -> Button { it * a } }
            else -> button.toInt().let { a -> Button { it * 10 + a } }
        }
    }

    fun part1() = solve(pushLimit = 3)

    fun part2() = solve(valueLimit = 9999)

    private fun solve(valueLimit: Int = Int.MAX_VALUE, pushLimit: Int = Int.MAX_VALUE): Int {
        val values = mutableSetOf(0)
        var newValues = values.toSet()
        var pushes = 0
        while (newValues.isNotEmpty() && pushes < pushLimit) {
            newValues = newValues.flatMap { value -> buttons.map { button -> button.push(value) } }
                .filter { it <= valueLimit && it !in values }.toSet()
            values += newValues
            pushes++
        }
        return values.sum()
    }
}
