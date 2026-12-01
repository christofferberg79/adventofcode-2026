package cberg.aoc2025

import kotlin.test.Test
import kotlin.test.assertEquals

class Test {
    @Test
    fun day1() {
        assertEquals(186276, Day1(Input("day1_ex1")).part1())
        assertEquals(59343240, Day1(Input("day1")).part1())
        assertEquals(193050, Day1(Input("day1_ex1")).part2())
        assertEquals(305154080, Day1(Input("day1")).part2())
    }
}