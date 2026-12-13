package cberg.aoc2026

import cberg.aoc2026.dijkstra.dijkstra
import kotlin.collections.indices

class Day12(input: Input) {

    private data class Room(val name: Char, val recursive: CharGrid, val mundane: CharGrid)

    private val rooms =
        input.lines().split { it.isEmpty() }.filter { it.isNotEmpty() }.windowed(3, 3).associate { (a, b, c) ->
            val name = a.single()[6]
            val recursive = b.toCharGrid()
            val mundane = c.toCharGrid()
            name to Room(name, recursive, mundane)
        }

    private enum class Door { N, E, S, W }

    private val doorPairs = listOf(
        Door.W to Door.N, Door.W to Door.E, Door.W to Door.S, Door.E to Door.N, Door.E to Door.S, Door.N to Door.S
    )

    private operator fun Room.get(door: Door) = when (door) {
        Door.N -> Vector(mundane[0].lastIndex / 2, 0)
        Door.E -> Vector(mundane[mundane.lastIndex / 2].lastIndex, mundane.lastIndex / 2)
        Door.S -> Vector(mundane[mundane.lastIndex].lastIndex / 2, mundane.lastIndex)
        Door.W -> Vector(0, mundane.lastIndex / 2)
    }

    private val mundanePaths = rooms.mapValues { (_, room) ->
        doorPairs.associateWith { (from, to) ->
            dijkstra(room[from], room[to]) { from ->
                from.adjacents.filter { pos -> room.mundane.getOrNull(pos) == '.' }.map { pos -> pos to 1 }
            }?.cost
        }.filterValues { it != null }
    }

    fun part1(expansions: Int): Int {
        val grid = expand(rooms.getValue('T').recursive, expansions)

//        println("Size: ${grid.size}")

        val result = grid.indices.map { y -> Vector(0, y) }.filter { grid[it] == '.' }.mapNotNull { start ->
            dijkstra(start, isGoal = { pos -> pos.x == grid[pos.y].lastIndex }) { from ->
                from.adjacents.filter { pos -> grid.getOrNull(pos) == '.' }.map { pos -> pos to 1 }
            }
        }.minBy { it.cost }

//        val path = result.getAPath()
//        println("path length: ${path.size - 1}")
//        println("path is unique: ${result.hasUniquePath()}")
//        println()
//        grid[path.first()] = 'S'
//        path.drop(1).forEach { grid[it] = 'O' }
//        grid.positionsOf('.').forEach { grid[it] = ' ' }
//        grid.positionsOf('#').forEach { grid[it] = ' ' }
//        grid.filterNot { row -> row.all { it == ' ' } }.forEach { println(it.joinToString("")) }
//        println()
//        println()

        return result.cost
    }

    private fun expand(grid: CharGrid, expansions: Int): CharGrid {
        if (expansions < 0) {
            return grid
        }

        val factor = rooms.values.first().mundane.size

        val size = grid.size * factor

        val expanded: CharGrid = List(size) { MutableList(size) { ' ' } }
        for (y in grid.indices) for (x in grid[y].indices) {
            val subRoom = rooms.getValue(grid[y][x])
            val subMap = if (expansions == 0) subRoom.mundane else subRoom.recursive
            for (sy in subMap.indices) for (sx in subMap.indices) {
                expanded[y * factor + sy][x * factor + sx] = subMap[sy][sx]
            }
        }
        return expand(expanded, expansions - 1)
    }

    private fun printRooms() {
        for ((name, recursive, mundane) in rooms.values) {
            println("Room \"$name\":")
            println()
            recursive.forEach { println(it.joinToString("")) }
            println()
            mundane.forEach { println(it.joinToString("")) }
            println()
            println()
        }
    }

    fun part2() = 0
}
