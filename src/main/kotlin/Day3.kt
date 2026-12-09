package cberg.aoc2026

import kotlin.math.min

class Day3(input: Input) {

    private val grid = input.charGrid()

    fun part1() = grid.positionsOf('#').sumOf { pos -> squaresStartingAt(pos) }

    private fun squaresStartingAt(pos: Vector) = sizesStartingAt(pos).count { size -> hasTreesAtCorners(pos, size) }

    private fun sizesStartingAt(pos: Vector) = 1..min(grid[pos.y].lastIndex - pos.x, grid.lastIndex - pos.y)

    private fun hasTreesAtCorners(pos: Vector, size: Int) = corners(pos, size).all { c -> grid[c] == '#' }

    private fun corners(pos: Vector, size: Int) =
        listOf(pos, Vector(pos.x + size, pos.y), Vector(pos.x, pos.y + size), Vector(pos.x + size, pos.y + size))

    fun part2() = grid.positionsOf('#').sumOf { pos -> rotatedSquaresStartingAt(pos) }

    private fun rotatedSquaresStartingAt(pos: Vector) =
        sidesStartingAt(pos).count { side -> hasTreesAtCorners(pos, side) }

    private fun sidesStartingAt(pos: Vector) = buildList {
        for (dx in 1..grid[pos.y].lastIndex - pos.x) {
            for (dy in 0..grid.lastIndex - pos.y) {
                add(Vector(dx, dy))
            }
        }
    }

    private fun hasTreesAtCorners(pos: Vector, side: Vector) = corners(pos, side).all { c -> grid.getOrNull(c) == '#' }

    private fun corners(pos: Vector, side: Vector) =
        listOf(pos, pos + side, pos + side.turnRight(), pos + side + side.turnRight())
}
