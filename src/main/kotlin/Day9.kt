package cberg.aoc2026

class Day9(input: Input) {

    private val grid = input.charGrid()

    fun part1(): Long {
        completeGrid()
        return calcPrintTime()
    }

    private fun calcPrintTime(): Long = grid.positions().sumOf { p -> base(p) * (1 + p.y + p.x * 1000) }

    private fun completeGrid() {
        val todo = grid.positionsOf('.').toMutableList()
        while (todo.isNotEmpty()) {
            val p = todo.removeFirst()
            if (grid.getOrNull(p) == '.') {
                getCandidates(p).singleOrNull()?.let { grid[p] = it }
                if (grid[p] != '.') {
                    Dir.nesw.forEach { todo.add(p + it) }
                }
            }
        }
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

    private fun getCandidates(p: Vector): Set<Char> {
        val (n, e, s, w) = Dir.nesw.map { grid.getOrNull(p + it) }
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

    fun part2(): Long {
        completeGrid()
//        printGrid()
        completeGrid2()
//        printGrid()
        return calcPrintTime()
    }

    private fun completeGrid2() {
        val dir = Dir.E
        val pos = grid.positionOf('F') + dir
//        println("Starting at $pos (${grid[pos]}) with dir $dir")
        val toVisit = grid.positions().count { grid[it] !in ".#" }

//        val found = find(pos, dir, toVisit, pos)
        val found = find2(pos, dir, toVisit)
        if (!found) {
            error("not found")
        }
    }

    private fun find(pos: Vector, dir: Vector, toVisit: Int, target: Vector): Boolean {
        var pos = pos
        var dir = dir
        var toVisit = toVisit

        while (grid[pos] != '.') {
            dir = nextDir(pos, dir)
            pos += dir
            toVisit--
            if (pos == target) {
                return toVisit == 0
            }
        }

        for (candidate in getCandidates(pos)) {
            grid[pos] = candidate
            val nextDir = nextDir(pos, dir)
            val nextPos = pos + nextDir

            if (find(nextPos, nextDir, toVisit, target)) {
                return true
            }
        }
        grid[pos] = '.'
        return false
    }

    private fun find2(pos: Vector, dir: Vector, toVisit: Int): Boolean {
        val finder = PathFinder(pos, toVisit)

        finder.goto(pos, dir)

        while (finder.hasState()) {
            val state = finder.state()

            if (state.candidates.isNotEmpty()) {
                grid[state.pos] = state.candidates.removeLast()
                val dir = nextDir(state.pos, state.dir)
                val pos = state.pos + dir
                finder.goto(pos, dir)
            } else {
                finder.backtrack()
            }

            if (finder.foundIt()) {
                return true
            }
        }

        return false
    }

    private inner class PathFinder(private val target: Vector, private val toVisit: Int) {
        private var visited = 0
        private val stack = mutableListOf<State>()

        fun goto(pos: Vector, dir: Vector) {
            if (pos == target && visited != 0) return

            val original = grid[pos]
            if (original != '.') visited++
            val candidates = if (original == '.') getCandidates(pos) else listOf(original)
            stack.add(State(pos, dir, candidates.toMutableList(), original))
        }

        fun backtrack() {
            val state = stack.removeLast()
            grid[state.pos] = state.original
            if (state.original != '.') visited--
        }

        fun hasState() = stack.isNotEmpty()

        fun state() = stack.last()

        fun foundIt() = visited == toVisit
    }

    private class State(val pos: Vector, val dir: Vector, val candidates: MutableList<Char>, val original: Char)

    private fun nextDir(pos: Vector, dir: Vector): Vector = when (grid[pos]) {
        '|' -> dir
        '-' -> dir
        'F' -> if (dir == Dir.N) Dir.E else Dir.S
        '7' -> if (dir == Dir.N) Dir.W else Dir.S
        'L' -> if (dir == Dir.S) Dir.E else Dir.N
        'J' -> if (dir == Dir.S) Dir.W else Dir.N
        else -> error("unexpected value: ${grid[pos]}")
    }
}
