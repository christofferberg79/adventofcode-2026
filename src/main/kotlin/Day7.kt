package cberg.aoc2026

class Day7(input: Input) {

    private val instructions = input.lines().associate { it.substringBefore(" ") to it.substringAfter(" ") }

    fun part1() = toString(find("SHOVEL"))

    private fun toString(pos: Vector): String = "${pos.x},${pos.y}"

    private fun find(target: String): Vector = instructions.getValue(target).let { inst ->
        when {
            inst.startsWith("is at ") -> Vector(inst.substringAfterLast(" "))
            inst.startsWith("is between ") -> inst.split(" ").let { (find(it[2]) + find(it[4])) / 2 }
            else -> inst.split(" ").let { find(it[3]) + Vector(it[1]) }
        }
    }

    private fun Vector(string: String): Vector = string.split(",").let { (x, y) -> Vector(x.toInt(), y.toInt()) }

    fun part2() = 0
}
