package cberg.aoc2026

class Day10(private val input: Input) {

    fun part1() = input.lines().split { it.isEmpty() }.map { it.toCharGrid() }
        .map { grid -> grid.positionsOf('@').sumOf { robot -> solve(grid, robot).toLong() } }.reduce(Long::times)

    private fun solve(grid: CharGrid, robot: Vector): Int {
        val todo = mutableListOf(robot to 0)
        val done = mutableSetOf<Vector>()

        while (todo.isNotEmpty()) {
            val (robot, steps) = todo.removeFirst()

            if (grid[robot] == 'S') {
                return steps
            }

            done += robot

            for (dir in Dir.nesw) {
                val next = robot + dir
                if (grid[next] != '#' && next !in done) {
                    todo += next to steps + 1
                }
            }
        }

        error("couldn't find shelter")
    }

    fun part2() = input.lines().split { it.isEmpty() }.map { it.toCharGrid() }
        .map { grid -> solve2(grid) }
        .reduce(Long::times)

    private fun solve2(grid: CharGrid): Long {
        val shelters = grid.positionsOf('S').sortedBy { it.x }
        val robots = grid.positionsOf('@').sortedBy { it.x }

        val todo = mutableMapOf(robots to 0L)
        val done = mutableSetOf<List<Vector>>()

        while (todo.isNotEmpty()) {
            val (robots, steps) = todo.minBy { it.value }
            todo -= robots

            if (robots == shelters) {
                return steps
            }

            done += robots

            for (dir in Dir.nesw) {
                val next =
                    robots.map { robot -> (robot + dir).let { candidate -> if (grid[candidate] != '#') candidate else robot } }
                if (next !in done && next !in todo) {
                    todo += next to steps + 1
                }
            }
        }

        error("couldn't find shelter")
    }
}
