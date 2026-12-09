package cberg.aoc2026

class Day6(input: Input) {

    private val spec = input.lines().map { line ->
        line.split("-").let { (from, to) ->
            from.toInt() to to.split(",").map { it.toInt() }
        }
    }

    private val connections =
        spec.flatMap { (fromId, toIds) -> toIds + fromId }.toSet().associateWith { mutableSetOf<Int>() }.toMutableMap()
            .also {
                for ((fromId, toIds) in spec) {
                    for (toId in toIds) {
                        it.getValue(fromId) += toId
                        it.getValue(toId) += fromId
                    }
                }
            }


    fun part1(): Int {
        while (connections.size > 1) {
            connections.filterValues { it.size < 4 }.forEach { (fromId, toIds) ->
                connections.remove(fromId)
                for (toId in toIds) {
                    connections.get(toId)?.remove(fromId)
                }
            }
        }
        return connections.keys.single()
    }

    fun part2(transformedCoordinates: String, targetId: Int): String {
        val grid = mutableMapOf<Int, Vector>()

        // First corner
        var id = connections.keys.first { connections.getValue(it).size == 2 }
        var pos = Vector(0, 0)

        grid[id] = pos

        val todo = mutableListOf(id)

        // First row
        while (true) {
            id = connections.getValue(id).first { it !in grid && connections.getValue(it).size < 4 }
            pos += Dir.E
            grid[id] = pos
            todo += id
            if (connections.getValue(id).size == 2) {
                break // reached the other corner
            }
        }

        // The rest of the rows
        while (todo.isNotEmpty()) {
            val id = todo.removeFirst()
            connections.getValue(id).singleOrNull { it !in grid }?.let { below ->
                todo += below
                grid[below] = grid.getValue(id) + Dir.S
            }
        }

        val (p1p, p2p) = transformedCoordinates.split(";")
            .map { it.split(",").let { (x, y) -> Vector(x.toInt(), y.toInt()) } }

        val transformations = listOf<Vector.() -> Vector>(
            { this },
            { -this },
            { turnLeft() },
            { turnRight() },
            { flipX() },
            { -flipX() },
            { flipX().turnLeft() },
            { flipX().turnRight() })

        val p1 = grid.getValue(1)
        val p2 = grid.getValue(2)
        val pT = grid.getValue(targetId)

        val transform = transformations.firstOrNull { transform -> p2p == p1p + (p2 - p1).transform() }
            ?: error("not a simple transformation")

        val pTp = p1p + (pT - p1).transform()

        return "${pTp.x},${pTp.y}"
    }

    private fun Vector.flipX() = Vector(-x, y)
}
