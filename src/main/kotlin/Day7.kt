package cberg.aoc2025

class Day7(private val input: Input) {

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

    private val isAt = Regex("([A-Z]+) is at (\\d+,\\d+)")
    private val isFrom = Regex("([A-Z]+) is ([+-]\\d+,[+-]\\d+) from ([A-Z]+)")
    private val isBetween = Regex("([A-Z]+) is between ([A-Z]+) and ([A-Z]+)")

    fun part2(target: String): String {
        val at = mutableMapOf<String, Vector?>()
        val from = mutableMapOf<String, MutableList<Pair<String, Vector>>>()
        val between = mutableMapOf<String, MutableList<Pair<String, String>>>()
        val beyond = mutableMapOf<String, MutableList<Pair<String, String>>>()
        val same = mutableMapOf<String, MutableSet<String>>()

        for (line in input.lines()) {
            isAt.matchEntire(line)?.destructured?.let { (a, p) -> at[a] = Vector(p) }
            isFrom.matchEntire(line)?.destructured?.let { (a, d, b) ->
                from.getOrPut(a) { mutableListOf() }.add(Pair(b, Vector(d)))
                from.getOrPut(b) { mutableListOf() }.add(Pair(a, -Vector(d)))
            }
            isBetween.matchEntire(line)?.destructured?.let { (a, b, c) ->
                between.getOrPut(a) { mutableListOf() }.add(Pair(b, c))
                beyond.getOrPut(b) { mutableListOf() }.add(Pair(a, c))
                beyond.getOrPut(c) { mutableListOf() }.add(Pair(a, b))
            }
        }

        for ((_, pairs) in between) {
            for (i in pairs.indices) {
                for (j in i + 1..pairs.lastIndex) {
                    val (ai, bi) = pairs[i]
                    val (aj, bj) = pairs[j]
                    if (ai == aj && bi != bj) {
                        same.getOrPut(bi) { mutableSetOf() }.add(bj)
                        same.getOrPut(bj) { mutableSetOf() }.add(bi)
                    }
                    if (ai == bi && aj != bj) {
                        same.getOrPut(aj) { mutableSetOf() }.add(bj)
                        same.getOrPut(bj) { mutableSetOf() }.add(aj)
                    }
                    if (ai == bj && aj != bi) {
                        same.getOrPut(aj) { mutableSetOf() }.add(bi)
                        same.getOrPut(bi) { mutableSetOf() }.add(aj)
                    }
                    if (aj == bi && ai != bj) {
                        same.getOrPut(ai) { mutableSetOf() }.add(bj)
                        same.getOrPut(bj) { mutableSetOf() }.add(ai)
                    }
                    if (aj == bj && ai != bi) {
                        same.getOrPut(ai) { mutableSetOf() }.add(bi)
                        same.getOrPut(bi) { mutableSetOf() }.add(ai)
                    }
                    if (bi == bj && ai != aj) {
                        same.getOrPut(ai) { mutableSetOf() }.add(aj)
                        same.getOrPut(aj) { mutableSetOf() }.add(ai)
                    }
                }
            }
        }

        val middles = between.keys.toList()
        for (i in middles.indices) {
            for (j in i + 1..middles.lastIndex) {
                if (between[middles[i]]!!.any { (ai, bi) ->
                        between[middles[j]]!!.any { (aj, bj) ->
                            ai == aj && bi == bj || ai == bj && bi == aj
                        }
                    }) {
                    same.getOrPut(middles[i]) { mutableSetOf() }.add(middles[j])
                    same.getOrPut(middles[j]) { mutableSetOf() }.add(middles[i])
                }
            }
        }

        fun find2(target: String, path: Set<String> = emptySet()): Vector? {
            if (target in path) return null

            //println("Trying to find $target")

            at[target]?.let { return it }

            same[target]?.firstNotNullOfOrNull { same -> find2(same, path + target) }?.let { return it }

            from[target]?.firstNotNullOfOrNull { (from, dist) -> find2(from, path + target)?.plus(dist) }
                ?.let { return it }

            between[target]?.firstNotNullOfOrNull {
                find2(it.first, path + target)?.let { p1 ->
                    find2(it.second, path + target)?.let { p2 -> return (p1 + p2) / 2 }
                }
            }

            beyond[target]?.firstNotNullOfOrNull {
                find2(it.first, path + target)?.let { p1 ->
                    find2(it.second, path + target)?.let { p2 -> return p1 + p1 - p2 }
                }
            }

            return null
        }

        return toString(find2(target) ?: error("couldn't find it"))
    }
}
