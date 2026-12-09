package cberg.aoc2026

class Day9(input: Input) {

    private val grid = input.charGrid()

    fun part1(): Long {
        val todo = grid.positionsOf('.').toMutableList()
        while (todo.isNotEmpty()) {
            val p = todo.removeFirst()
            if (grid.getOrNull(p) == '.') {
                Dir.nesw.map { grid.getOrNull(p + it) }.let { (n, e, s, w) ->
                    getPossible(n, s, e, w).singleOrNull()?.let { grid[p] = it }
                }
                if (grid[p] != '.') {
                    Dir.nesw.forEach { todo.add(p + it) }
                }
            }
        }
        //printGrid()

        return grid.positions().sumOf { p -> base(p) * (1 + p.y + p.x * 1000) }
    }

    private fun base(p: Vector) = when (grid[p]) {
        '|' -> 2
        '-' -> 3
        'F' -> 5
        '7' -> 7
        'L' -> 11
        'J' -> 13
        else -> 0L
    }

    private fun getPossible(n: Char?, s: Char?, e: Char?, w: Char?): MutableSet<Char> {
        val possible = "|-F7LJ".toList().toMutableSet()

        if (n == null || n in "#-LJ") {
            possible -= '|'
            possible -= 'L'
            possible -= 'J'
        } else if (n in "|F7") {
            possible -= '-'
            possible -= 'F'
            possible -= '7'
        }

        if (e == null || e in "#|LF") {
            possible -= '-'
            possible -= 'L'
            possible -= 'F'
        } else if (e in "-J7") {
            possible -= '|'
            possible -= 'J'
            possible -= '7'
        }

        if (s == null || s in "#-7F") {
            possible -= '|'
            possible -= '7'
            possible -= 'F'
        } else if (s in "|LJ") {
            possible -= '-'
            possible -= 'L'
            possible -= 'J'
        }

        if (w == null || w in "#|7J") {
            possible -= '-'
            possible -= '7'
            possible -= 'J'
        } else if (w in "-FL") {
            possible -= '|'
            possible -= 'F'
            possible -= 'L'
        }

        return possible
    }

    private fun printGrid() {
        println(grid[1].joinToString("") { "=" })
        for (row in grid) {
            println(row.joinToString(""))
        }
    }

    fun part2() = 0
}
